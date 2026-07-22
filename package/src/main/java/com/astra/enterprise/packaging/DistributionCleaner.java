/*
 * Copyright (c) 2026 Astra Corporation. All rights reserved.
 */

package com.astra.enterprise.packaging;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;

import org.apache.maven.plugins.shade.DefaultShader;
import org.apache.maven.plugins.shade.ShadeRequest;
import org.apache.maven.plugins.shade.relocation.Relocator;
import org.apache.maven.plugins.shade.relocation.SimpleRelocator;
import org.apache.maven.plugins.shade.resource.ManifestResourceTransformer;
import org.apache.maven.plugins.shade.resource.ResourceTransformer;
import org.apache.maven.plugins.shade.resource.ServicesResourceTransformer;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipArchiveInputStream;
import org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream;
import org.apache.commons.compress.archivers.zip.ZipFile;
import org.apache.commons.compress.archivers.zip.Zip64Mode;
import org.codehaus.plexus.logging.Logger;
import org.codehaus.plexus.logging.console.ConsoleLogger;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;

/**
 * Removes unused distribution files and Maven metadata from an Astra distribution.
 */
public final class DistributionCleaner {

    private static final String MAVEN_METADATA_PREFIX = "META-INF/maven/";
    private static final String RELOCATED_PACKAGE = "com.astra.enterprise";
    private static final List<String> ORIGINAL_PACKAGES =
            Collections.unmodifiableList(Arrays.asList(
                    "org.glassfish",
                    "org.apache.catalina",
                    "org.apache.coyote",
                    "org.apache.tomcat",
                    "com.sun.enterprise",
                    "com.sun.appserv"));
    private static final List<String> COM_SUN_ENTERPRISE_RELOCATION_EXCLUDES =
            Collections.unmodifiableList(Arrays.asList(
                    "com.sun.enterprise.security.common.**",
                    "com.sun.enterprise.web.util.**"));
    private static final List<String> COM_SUN_APPSERV_RELOCATION_EXCLUDES =
            Collections.unmodifiableList(Arrays.asList(
                    "com.sun.appserv.security.**",
                    "com.sun.appserv.server.LifecycleEvent",
                    "com.sun.appserv.server.LifecycleEventContext",
                    "com.sun.appserv.server.LifecycleListener",
                    "com.sun.appserv.server.ServerLifecycleException"));
    private static final List<String> TEXT_RELOCATION_EXCLUDED_PACKAGES =
            Collections.unmodifiableList(Arrays.asList(
                    "com.sun.appserv.server.LifecycleEvent",
                    "com.sun.appserv.server.LifecycleEventContext",
                    "com.sun.appserv.server.LifecycleListener",
                    "com.sun.appserv.server.ServerLifecycleException",
                    "com.sun.appserv.security",
                    "com.sun.enterprise.v3.admin.AppServerMBeanServerBuilder",
                    "com.sun.enterprise.security.common",
                    "com.sun.enterprise.web.util"));
    private static final List<String> MANIFEST_RELOCATION_ATTRIBUTES =
            Collections.unmodifiableList(Arrays.asList(
                    "Bundle-Activator",
                    "Bundle-ClassPath",
                    "Bundle-SymbolicName",
                    "DynamicImport-Package",
                    "Fragment-Host",
                    "HK2-Import-Bundles",
                    "Require-Bundle"));
    private static final Set<String> UNUSED_FILES = new HashSet<>(Arrays.asList(
            "README.txt"));
    private static final String[] UNUSED_DIRECTORIES = {
        "META-INF/",
        "as/docs/",
        "as/domains/domain1/osgi-cache/",
        "mq/examples/",
        "mq/javadoc/"
    };

    private DistributionCleaner() {
    }

    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            throw new IllegalArgumentException("Usage: DistributionCleaner <input.zip> <output.zip>");
        }

        Path input = Paths.get(args[0]).toAbsolutePath().normalize();
        Path output = Paths.get(args[1]).toAbsolutePath().normalize();
        if (!Files.isRegularFile(input)) {
            throw new IOException("Distribution does not exist: " + input);
        }
        if (input.equals(output)) {
            throw new IllegalArgumentException("Input and output must be different files");
        }

        Files.createDirectories(output.getParent());
        Path temporaryOutput = output.resolveSibling(output.getFileName() + ".tmp");
        Files.deleteIfExists(temporaryOutput);

        CleanResult result;
        try {
            result = cleanDistribution(input, temporaryOutput);
            Files.move(temporaryOutput, output, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporaryOutput);
        }

        System.out.println("Cleaned distribution: " + output);
        System.out.println("JAR files scanned: " + result.jarsScanned);
        System.out.println("JAR files changed: " + result.jarsChanged);
        System.out.println("JAR files relocated: " + result.jarsRelocated);
        System.out.println("META-INF/maven entries removed: " + result.entriesRemoved);
        System.out.println("Unused distribution entries removed: "
                + result.distributionEntriesRemoved);
        System.out.println("Distribution text entries relocated: "
                + result.distributionEntriesRelocated);
    }

    static CleanResult cleanDistribution(Path input, Path output) throws IOException {
        CleanResult result = new CleanResult();
        try (ZipFile source = new ZipFile(input.toFile());
                OutputStream fileOutput = Files.newOutputStream(output);
                ZipArchiveOutputStream target = new ZipArchiveOutputStream(fileOutput)) {
            target.setUseZip64(Zip64Mode.AsNeeded);

            Enumeration<ZipArchiveEntry> entries = source.getEntries();
            while (entries.hasMoreElements()) {
                ZipArchiveEntry sourceEntry = entries.nextElement();
                if (isUnusedDistributionEntry(sourceEntry.getName())) {
                    result.distributionEntriesRemoved++;
                    continue;
                }

                byte[] content;
                try (InputStream entryInput = source.getInputStream(sourceEntry)) {
                    content = readAllBytes(entryInput);
                }

                if (!sourceEntry.isDirectory()
                        && sourceEntry.getName().toLowerCase(Locale.ROOT).endsWith(".jar")) {
                    result.jarsScanned++;
                    JarCleanResult jarResult = cleanJar(content, sourceEntry.getName());
                    content = jarResult.content;
                    if (jarResult.changed) {
                        result.jarsChanged++;
                    }
                    if (jarResult.relocated) {
                        result.jarsRelocated++;
                    }
                    if (jarResult.entriesRemoved > 0) {
                        result.entriesRemoved += jarResult.entriesRemoved;
                    }
                } else if (!sourceEntry.isDirectory()
                        && isRelocatableDistributionTextEntry(sourceEntry.getName())) {
                    byte[] relocatedContent =
                            relocateDistributionTextContent(sourceEntry.getName(), content);
                    if (!Arrays.equals(content, relocatedContent)) {
                        content = relocatedContent;
                        result.distributionEntriesRelocated++;
                    }
                }

                ZipArchiveEntry targetEntry = copyEntry(sourceEntry, content);
                target.putArchiveEntry(targetEntry);
                target.write(content);
                target.closeArchiveEntry();
            }
        }
        return result;
    }

    private static boolean isUnusedDistributionEntry(String entryName) {
        String normalized = entryName.replace('\\', '/');
        int firstSeparator = normalized.indexOf('/');
        String relativeName = firstSeparator < 0
                ? normalized
                : normalized.substring(firstSeparator + 1);

        if (UNUSED_FILES.contains(relativeName)) {
            return true;
        }
        for (String directory : UNUSED_DIRECTORIES) {
            if (relativeName.equals(directory.substring(0, directory.length() - 1))
                    || relativeName.startsWith(directory)) {
                return true;
            }
        }
        return false;
    }

    private static JarCleanResult cleanJar(byte[] sourceJar, String jarName) throws IOException {
        ShadeResult shadeResult = containsRelocationCandidate(sourceJar)
                ? relocateJar(sourceJar, jarName)
                : new ShadeResult(sourceJar, false);
        sourceJar = shadeResult.content;

        ByteArrayOutputStream cleanedJar = new ByteArrayOutputStream(sourceJar.length);
        int entriesRemoved = 0;
        boolean resourceContentRelocated = false;

        try (ZipArchiveInputStream source =
                        new ZipArchiveInputStream(new ByteArrayInputStream(sourceJar));
                ZipArchiveOutputStream target = new ZipArchiveOutputStream(cleanedJar)) {
            target.setUseZip64(Zip64Mode.AsNeeded);
            ZipArchiveEntry sourceEntry;
            while ((sourceEntry = source.getNextZipEntry()) != null) {
                byte[] content = readAllBytes(source);
                if (isMavenMetadata(sourceEntry.getName())) {
                    entriesRemoved++;
                    continue;
                }
                if (isRelocatableTextResource(sourceEntry.getName())) {
                    byte[] relocatedContent =
                            relocateResourceContent(jarName, sourceEntry.getName(), content);
                    if (!Arrays.equals(content, relocatedContent)) {
                        content = relocatedContent;
                        resourceContentRelocated = true;
                    }
                } else if (sourceEntry.getName().toLowerCase(Locale.ROOT).endsWith(".class")
                        && containsOriginalPackage(content)) {
                    byte[] relocatedContent = relocateClassStringConstants(content);
                    if (!Arrays.equals(content, relocatedContent)) {
                        content = relocatedContent;
                        resourceContentRelocated = true;
                    }
                }

                ZipArchiveEntry targetEntry = copyEntry(sourceEntry, content);
                target.putArchiveEntry(targetEntry);
                target.write(content);
                target.closeArchiveEntry();
            }
        }

        boolean metadataChanged = entriesRemoved > 0 || resourceContentRelocated;
        byte[] result = metadataChanged ? cleanedJar.toByteArray() : sourceJar;
        return new JarCleanResult(result, entriesRemoved, shadeResult.relocated || metadataChanged,
                shadeResult.relocated || resourceContentRelocated);
    }

    private static byte[] relocateClassStringConstants(byte[] content) {
        ClassReader reader = new ClassReader(content);
        ClassWriter writer = new ClassWriter(0);
        Remapper stringConstantRemapper = new Remapper() {
            @Override
            public Object mapValue(Object value) {
                if (value instanceof String) {
                    return relocateTextContent((String) value);
                }
                return super.mapValue(value);
            }
        };
        reader.accept(new ClassRemapper(writer, stringConstantRemapper), 0);
        return writer.toByteArray();
    }

    private static boolean containsRelocationCandidate(byte[] sourceJar) throws IOException {
        try (ZipArchiveInputStream source =
                        new ZipArchiveInputStream(new ByteArrayInputStream(sourceJar))) {
            ZipArchiveEntry sourceEntry;
            while ((sourceEntry = source.getNextZipEntry()) != null) {
                if (containsOriginalPackage(sourceEntry.getName().getBytes(StandardCharsets.US_ASCII))) {
                    return true;
                }
                if (!sourceEntry.isDirectory() && containsOriginalPackage(readAllBytes(source))) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean containsOriginalPackage(byte[] content) {
        for (String originalPackage : ORIGINAL_PACKAGES) {
            if (contains(content, originalPackage.getBytes(StandardCharsets.US_ASCII))
                    || contains(content, originalPackage.replace('.', '/')
                            .getBytes(StandardCharsets.US_ASCII))) {
                return true;
            }
        }
        return false;
    }

    private static boolean contains(byte[] content, byte[] pattern) {
        if (pattern.length == 0 || content.length < pattern.length) {
            return false;
        }
        int lastStart = content.length - pattern.length;
        for (int i = 0; i <= lastStart; i++) {
            int j = 0;
            while (j < pattern.length && content[i + j] == pattern[j]) {
                j++;
            }
            if (j == pattern.length) {
                return true;
            }
        }
        return false;
    }

    private static ShadeResult relocateJar(byte[] sourceJar, String jarName) throws IOException {
        Path tempDir = Files.createTempDirectory("astra-shade-");
        try {
            Path inputJar = tempDir.resolve("input.jar");
            Path outputJar = tempDir.resolve("output.jar");
            Files.write(inputJar, sourceJar);

            ShadeRequest request = new ShadeRequest();
            Set<File> jars = new LinkedHashSet<>();
            jars.add(inputJar.toFile());
            request.setJars(jars);
            request.setUberJar(outputJar.toFile());
            request.setFilters(Collections.emptyList());
            request.setRelocators(createRelocators());
            request.setResourceTransformers(createResourceTransformers());
            request.setShadeSourcesContent(true);

            DefaultShader shader = new DefaultShader();
            shader.enableLogging(new ConsoleLogger(Logger.LEVEL_WARN, "astra-shade"));
            try {
                shader.shade(request);
            } catch (Exception ex) {
                throw new IOException("Failed to relocate jar " + jarName, ex);
            }

            byte[] shadedJar = Files.readAllBytes(outputJar);
            return new ShadeResult(shadedJar, !Arrays.equals(sourceJar, shadedJar));
        } finally {
            deleteRecursively(tempDir);
        }
    }

    private static List<Relocator> createRelocators() {
        List<Relocator> relocators = new ArrayList<>(ORIGINAL_PACKAGES.size());
        for (String originalPackage : ORIGINAL_PACKAGES) {
            List<String> excludes = "com.sun.enterprise".equals(originalPackage)
                    ? COM_SUN_ENTERPRISE_RELOCATION_EXCLUDES
                    : "com.sun.appserv".equals(originalPackage)
                    ? COM_SUN_APPSERV_RELOCATION_EXCLUDES
                    : Collections.<String>emptyList();
            relocators.add(new SimpleRelocator(originalPackage,
                    relocationTarget(originalPackage),
                    Collections.<String>emptyList(), excludes));
        }
        return relocators;
    }

    private static String relocationTarget(String originalPackage) {
        if ("org.apache.catalina".equals(originalPackage)) {
            return "com.astra.enterprise.catalina";
        }
        if ("org.apache.coyote".equals(originalPackage)) {
            return "com.astra.enterprise.coyote";
        }
        if ("org.apache.tomcat".equals(originalPackage)) {
            return "com.astra.enterprise.appserver";
        }
        return RELOCATED_PACKAGE;
    }

    private static List<ResourceTransformer> createResourceTransformers() {
        List<ResourceTransformer> transformers = new ArrayList<>(3);
        ManifestResourceTransformer manifestTransformer = new ManifestResourceTransformer();
        manifestTransformer.setAdditionalAttributes(MANIFEST_RELOCATION_ATTRIBUTES);
        transformers.add(manifestTransformer);
        transformers.add(new ServicesResourceTransformer());
        transformers.add(new TextDescriptorResourceTransformer());
        return transformers;
    }

    private static void deleteRecursively(Path path) throws IOException {
        if (!Files.exists(path)) {
            return;
        }
        if (Files.isDirectory(path)) {
            try (java.util.stream.Stream<Path> children = Files.list(path)) {
                for (Path child : (Iterable<Path>) children::iterator) {
                    deleteRecursively(child);
                }
            }
        }
        Files.deleteIfExists(path);
    }

    private static boolean isMavenMetadata(String entryName) {
        String normalized = entryName.replace('\\', '/');
        return normalized.equals("META-INF/maven")
                || normalized.startsWith(MAVEN_METADATA_PREFIX);
    }

    private static boolean isRelocatableTextResource(String entryName) {
        String normalized = entryName.replace('\\', '/');
        return "META-INF/MANIFEST.MF".equalsIgnoreCase(normalized)
                || normalized.startsWith("META-INF/services/")
                || normalized.startsWith("META-INF/hk2-locator/")
                || normalized.startsWith("META-INF/inhabitants/")
                || normalized.startsWith("META-INF/hiddenservices/")
                || normalized.startsWith("OSGI-INF/")
                || normalized.endsWith(".bnd")
                || normalized.endsWith(".cfg")
                || normalized.endsWith(".config")
                || normalized.endsWith(".html")
                || normalized.endsWith(".properties")
                || normalized.endsWith(".txt")
                || normalized.endsWith(".xml")
                || normalized.matches(".*\\.\\d+")
                || normalized.equals("skip-annotation-class-list");
    }

    private static boolean isRelocatableDistributionTextEntry(String entryName) {
        String normalized = entryName.replace('\\', '/').toLowerCase(Locale.ROOT);
        return normalized.endsWith("/meta-inf/manifest.mf")
                || normalized.equals("meta-inf/manifest.mf")
                || normalized.endsWith(".bat")
                || normalized.endsWith(".bak")
                || normalized.endsWith(".conf")
                || normalized.endsWith(".config")
                || normalized.endsWith(".cfg")
                || normalized.endsWith(".ini")
                || normalized.endsWith(".policy")
                || normalized.endsWith(".properties")
                || normalized.endsWith(".sh")
                || normalized.endsWith(".txt")
                || normalized.endsWith(".xml");
    }

    private static byte[] relocateResourceContent(String jarName, String entryName, byte[] content)
            throws IOException {
        String normalizedEntryName = entryName.replace('\\', '/');
        if ("META-INF/MANIFEST.MF".equalsIgnoreCase(entryName.replace('\\', '/'))) {
            return relocateManifestContent(content);
        }
        byte[] relocatedContent = relocateTextContent(content);
        if (jarName.replace('\\', '/').endsWith("/jersey-astra-ejb.jar")
                && "META-INF/services/com.astra.enterprise.jersey.server.spi.ComponentProvider"
                        .equals(normalizedEntryName)) {
            return removeTextResourceLines(relocatedContent,
                    Collections.singleton(
                            "com.astra.enterprise.jersey.gf.ejb.internal.EjbComponentProvider"));
        }
        if (jarName.replace('\\', '/').endsWith("/security.jar")
                && normalizedEntryName.startsWith("META-INF/hk2-locator/")) {
            String descriptor = new String(relocatedContent, StandardCharsets.ISO_8859_1);
            descriptor = descriptor.replace("com.astra.enterprise.security.common.",
                    "com.sun.enterprise.security.common.");
            return descriptor.getBytes(StandardCharsets.ISO_8859_1);
        }
        return relocatedContent;
    }

    private static byte[] removeTextResourceLines(byte[] content, Set<String> linesToRemove) {
        String text = new String(content, StandardCharsets.ISO_8859_1);
        String[] lines = text.split("\\r?\\n", -1);
        List<String> retainedLines = new ArrayList<>(lines.length);
        for (String line : lines) {
            if (!linesToRemove.contains(line.trim())) {
                retainedLines.add(line);
            }
        }
        return String.join("\n", retainedLines).getBytes(StandardCharsets.ISO_8859_1);
    }

    private static byte[] relocateDistributionTextContent(String entryName, byte[] content)
            throws IOException {
        String normalized = entryName.replace('\\', '/').toLowerCase(Locale.ROOT);
        if (normalized.endsWith("/meta-inf/manifest.mf")
                || normalized.equals("meta-inf/manifest.mf")) {
            return relocateDistributionManifestContent(content);
        }
        return relocateTextContent(content);
    }

    private static byte[] relocateDistributionManifestContent(byte[] content) throws IOException {
        byte[] relocatedContent = relocateTextContent(content);
        Manifest manifest = new Manifest(new ByteArrayInputStream(relocatedContent));
        Attributes attributes = manifest.getMainAttributes();
        fixAdminGuiApplicationManifest(attributes);

        ByteArrayOutputStream output = new ByteArrayOutputStream(relocatedContent.length);
        manifest.write(output);
        return output.toByteArray();
    }

    private static byte[] relocateManifestContent(byte[] content) throws IOException {
        byte[] relocatedContent = relocateTextContent(content);
        Manifest manifest = new Manifest(new ByteArrayInputStream(relocatedContent));
        Attributes attributes = manifest.getMainAttributes();
        deduplicateManifestClauses(attributes, "Import-Package");
        deduplicateManifestClauses(attributes, "DynamicImport-Package");
        deduplicateManifestClauses(attributes, "Export-Package");
        normalizeFighterFishRelocatedImports(attributes);
        fixLegacyAppservLifecycleApiManifest(attributes);
        fixLegacySecurityCommonManifest(attributes);
        fixWebservicesRpcHandlerImport(attributes);
        fixWebservicesExportUses(attributes);
        fixEjbApiRpcHandlerSplitPackage(attributes);
        removeKnownRelocatedSplitPackageExports(attributes);
        if (!isBootstrapBundleManifest(attributes)) {
            removeSelfImports(attributes, bundleSymbolicName(attributes));
        }

        ByteArrayOutputStream output = new ByteArrayOutputStream(relocatedContent.length);
        manifest.write(output);
        return output.toByteArray();
    }

    private static void fixAdminGuiApplicationManifest(Attributes attributes) {
        if (attributes.getValue("Astra-require-services") == null
                || attributes.getValue("HK2-Import-Bundles") == null) {
            return;
        }
        addManifestClause(attributes, "HK2-Import-Bundles",
                "com.astra.enterprise.main.common.astra-ee-api");
    }

    private static void deduplicateManifestClauses(Attributes attributes, String attributeName) {
        String value = attributes.getValue(attributeName);
        if (value == null) {
            return;
        }

        Map<String, String> clauses = new LinkedHashMap<>();
        for (String clause : splitManifestClauses(value)) {
            String trimmed = clause.trim();
            if (!trimmed.isEmpty()) {
                clauses.putIfAbsent(manifestClauseName(trimmed), trimmed);
            }
        }
        attributes.putValue(attributeName, String.join(",", clauses.values()));
    }

    private static void removeSelfImports(Attributes attributes, String symbolicName) {
        String imports = attributes.getValue("Import-Package");
        String exports = attributes.getValue("Export-Package");
        if (imports == null || exports == null) {
            return;
        }

        Set<String> exportedPackageNames = new HashSet<>();
        for (String clause : splitManifestClauses(exports)) {
            String trimmed = clause.trim();
            if (!trimmed.isEmpty()) {
                exportedPackageNames.add(manifestClauseName(trimmed));
            }
        }

        List<String> retainedImports = new ArrayList<>();
        for (String clause : splitManifestClauses(imports)) {
            String trimmed = clause.trim();
            String clauseName = manifestClauseName(trimmed);
            if (!trimmed.isEmpty()
                    && (!exportedPackageNames.contains(clauseName)
                    || shouldRetainSelfImport(symbolicName, clauseName))) {
                retainedImports.add(trimmed);
            }
        }
        if (retainedImports.isEmpty()) {
            attributes.remove(new Attributes.Name("Import-Package"));
        } else {
            attributes.putValue("Import-Package", String.join(",", retainedImports));
        }
    }

    private static boolean shouldRetainSelfImport(String symbolicName, String packageName) {
        return "com.astra.enterprise.main.security".equals(symbolicName)
                && "com.astra.enterprise.security.common".equals(packageName)
                || "com.astra.enterprise.main.common.util".equals(symbolicName)
                && "com.astra.enterprise.server".equals(packageName);
    }

    private static void fixLegacyAppservLifecycleApiManifest(Attributes attributes) {
        String symbolicName = bundleSymbolicName(attributes);
        if ("com.astra.enterprise.main.common.astra-api".equals(symbolicName)) {
            removeManifestClauses(attributes, "Export-Package",
                    Collections.singleton("com.astra.enterprise.server"));
            addManifestClause(attributes, "Export-Package",
                    "com.sun.appserv.server;uses:=\"javax.naming\";version=\"1.0\"");
        } else if ("com.astra.enterprise.main.common.astra-ee-api".equals(symbolicName)) {
            removeManifestClauses(attributes, "Export-Package",
                    Collections.singleton("com.astra.enterprise.security"));
            addManifestClause(attributes, "Export-Package",
                    "com.sun.appserv.security;uses:=\"javax.servlet.http\";version=\"1.0.0\"");
        } else if ("com.astra.enterprise.main.core.kernel".equals(symbolicName)) {
            addManifestClause(attributes, "Import-Package",
                    "com.sun.appserv.server;version=\"[1.0,2)\"");
        }
        if (!"com.astra.enterprise.main.common.astra-ee-api".equals(symbolicName)
                && importsPackage(attributes, "com.astra.enterprise.security")) {
            addManifestClause(attributes, "Import-Package",
                    "com.sun.appserv.security;version=\"[1.0,2)\"");
        }
    }

    private static void fixLegacySecurityCommonManifest(Attributes attributes) {
        String symbolicName = bundleSymbolicName(attributes);
        if ("com.astra.enterprise.main.security".equals(symbolicName)) {
            removeManifestClauses(attributes, "Export-Package",
                    Collections.singleton("com.astra.enterprise.security.common"));
            addManifestClause(attributes, "Export-Package",
                    "com.sun.enterprise.security.common;version=\"1.0.0\"");
            return;
        }
        if (!"com.astra.enterprise.main.common.util".equals(symbolicName)
                && importsPackage(attributes, "com.astra.enterprise.security.common")) {
            addManifestClause(attributes, "Import-Package",
                    "com.sun.enterprise.security.common;version=\"[1.0,2)\"");
        }
    }

    private static void fixWebservicesRpcHandlerImport(Attributes attributes) {
        String symbolicName = bundleSymbolicName(attributes);
        if (!"com.astra.enterprise.main.security.webservices.security".equals(symbolicName)
                && !"com.astra.enterprise.main.webservices.jsr109-impl".equals(symbolicName)) {
            return;
        }
        if (!importsPackage(attributes, "javax.xml.rpc.handler")) {
            return;
        }

        removeManifestClauses(attributes, "Import-Package",
                Collections.singleton("javax.xml.rpc.handler"));
        addManifestClause(attributes, "Import-Package",
                "javax.xml.rpc.handler;version=\"[1.1,1.1.1)\"");
    }

    private static void fixWebservicesExportUses(Attributes attributes) {
        if (!"com.astra.enterprise.main.webservices.jsr109-impl".equals(bundleSymbolicName(attributes))) {
            return;
        }

        for (String rpcSpiPackage : Arrays.asList(
                "com.sun.xml.rpc.spi",
                "com.sun.xml.rpc.spi.model",
                "com.sun.xml.rpc.spi.runtime",
                "com.sun.xml.rpc.spi.tools")) {
            removeUsesPackage(attributes, "com.astra.enterprise.webservices", rpcSpiPackage);
            removeUsesPackage(attributes, "com.astra.enterprise.webservices.monitoring", rpcSpiPackage);
        }
    }

    private static void fixEjbApiRpcHandlerSplitPackage(Attributes attributes) {
        if (!"jakarta.ejb-api".equals(bundleSymbolicName(attributes))) {
            return;
        }

        removeManifestClauses(attributes, "Export-Package",
                Collections.singleton("javax.xml.rpc.handler"));
        removeManifestClauses(attributes, "Import-Package",
                Collections.singleton("javax.xml.rpc.handler"));
        addManifestClause(attributes, "Import-Package",
                "javax.xml.rpc.handler;version=\"[1.1,1.1.1)\"");
    }

    private static void removeKnownRelocatedSplitPackageExports(Attributes attributes) {
        String symbolicName = bundleSymbolicName(attributes);
        if ("com.astra.enterprise.main.web.glue".equals(symbolicName)) {
            removeManifestClauses(attributes, "Export-Package",
                    Collections.singleton("com.astra.enterprise.web.util"));
        }
    }

    private static void normalizeFighterFishRelocatedImports(Attributes attributes) {
        if (!bundleSymbolicName(attributes).startsWith("com.astra.enterprise.fighterfish.")) {
            return;
        }

        String imports = attributes.getValue("Import-Package");
        if (imports == null) {
            return;
        }

        List<String> normalizedImports = new ArrayList<>();
        for (String clause : splitManifestClauses(imports)) {
            String trimmed = clause.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            if (manifestClauseName(trimmed).startsWith(RELOCATED_PACKAGE + ".")) {
                normalizedImports.add(removeManifestParameter(trimmed, "version"));
            } else {
                normalizedImports.add(trimmed);
            }
        }
        attributes.putValue("Import-Package", String.join(",", normalizedImports));
    }

    private static boolean importsPackage(Attributes attributes, String packageName) {
        String imports = attributes.getValue("Import-Package");
        if (imports == null) {
            return false;
        }
        for (String clause : splitManifestClauses(imports)) {
            if (packageName.equals(manifestClauseName(clause.trim()))) {
                return true;
            }
        }
        return false;
    }

    private static void addManifestClause(Attributes attributes, String attributeName, String clause) {
        String currentValue = attributes.getValue(attributeName);
        String clauseName = manifestClauseName(clause);
        List<String> clauses = new ArrayList<>();
        if (currentValue != null) {
            for (String currentClause : splitManifestClauses(currentValue)) {
                String trimmed = currentClause.trim();
                if (!trimmed.isEmpty()) {
                    if (clauseName.equals(manifestClauseName(trimmed))) {
                        return;
                    }
                    clauses.add(trimmed);
                }
            }
        }
        clauses.add(clause);
        attributes.putValue(attributeName, String.join(",", clauses));
    }

    private static String removeManifestParameter(String clause, String parameterName) {
        List<String> parameters = splitManifestParameters(clause);
        if (parameters.isEmpty()) {
            return clause;
        }

        List<String> retainedParameters = new ArrayList<>();
        retainedParameters.add(parameters.get(0).trim());
        String assignmentPrefix = parameterName + "=";
        String directivePrefix = parameterName + ":=";
        for (int i = 1; i < parameters.size(); i++) {
            String parameter = parameters.get(i).trim();
            if (!parameter.startsWith(assignmentPrefix)
                    && !parameter.startsWith(directivePrefix)) {
                retainedParameters.add(parameter);
            }
        }
        return String.join(";", retainedParameters);
    }

    private static void removeUsesPackage(Attributes attributes, String exportedPackage, String usedPackageToRemove) {
        String exports = attributes.getValue("Export-Package");
        if (exports == null) {
            return;
        }

        List<String> updatedExports = new ArrayList<>();
        for (String clause : splitManifestClauses(exports)) {
            String trimmed = clause.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            if (exportedPackage.equals(manifestClauseName(trimmed))) {
                updatedExports.add(removeUsesPackageFromClause(trimmed, usedPackageToRemove));
            } else {
                updatedExports.add(trimmed);
            }
        }
        attributes.putValue("Export-Package", String.join(",", updatedExports));
    }

    private static String removeUsesPackageFromClause(String clause, String usedPackageToRemove) {
        List<String> parameters = splitManifestParameters(clause);
        if (parameters.isEmpty()) {
            return clause;
        }

        List<String> updatedParameters = new ArrayList<>();
        updatedParameters.add(parameters.get(0).trim());
        for (int i = 1; i < parameters.size(); i++) {
            String parameter = parameters.get(i).trim();
            if (parameter.startsWith("uses:=")) {
                String updatedUses = removePackageFromUsesValue(parameter.substring("uses:=".length()),
                        usedPackageToRemove);
                if (!updatedUses.isEmpty()) {
                    updatedParameters.add("uses:=\"" + updatedUses + "\"");
                }
            } else {
                updatedParameters.add(parameter);
            }
        }
        return String.join(";", updatedParameters);
    }

    private static String removePackageFromUsesValue(String usesValue, String usedPackageToRemove) {
        String unquoted = stripQuotes(usesValue.trim());
        List<String> retainedUses = new ArrayList<>();
        for (String usedPackage : unquoted.split(",")) {
            String trimmed = usedPackage.trim();
            if (!trimmed.isEmpty() && !usedPackageToRemove.equals(trimmed)) {
                retainedUses.add(trimmed);
            }
        }
        return String.join(",", retainedUses);
    }

    private static String stripQuotes(String value) {
        if (value.length() >= 2 && value.startsWith("\"") && value.endsWith("\"")) {
            return value.substring(1, value.length() - 1);
        }
        return value;
    }

    private static List<String> splitManifestParameters(String value) {
        List<String> parameters = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            if (ch == '"') {
                quoted = !quoted;
            }
            if (ch == ';' && !quoted) {
                parameters.add(current.toString());
                current.setLength(0);
            } else {
                current.append(ch);
            }
        }
        parameters.add(current.toString());
        return parameters;
    }

    private static void removeManifestClauses(Attributes attributes, String attributeName,
            Set<String> clauseNamesToRemove) {
        String value = attributes.getValue(attributeName);
        if (value == null) {
            return;
        }

        List<String> retainedClauses = new ArrayList<>();
        for (String clause : splitManifestClauses(value)) {
            String trimmed = clause.trim();
            if (!trimmed.isEmpty()
                    && !clauseNamesToRemove.contains(manifestClauseName(trimmed))) {
                retainedClauses.add(trimmed);
            }
        }
        if (retainedClauses.isEmpty()) {
            attributes.remove(new Attributes.Name(attributeName));
        } else {
            attributes.putValue(attributeName, String.join(",", retainedClauses));
        }
    }

    private static boolean isBootstrapBundleManifest(Attributes attributes) {
        return "com.astra.enterprise.main.core.astra".equals(bundleSymbolicName(attributes));
    }

    private static String bundleSymbolicName(Attributes attributes) {
        String symbolicName = attributes.getValue("Bundle-SymbolicName");
        if (symbolicName == null) {
            return "";
        }
        int directiveStart = symbolicName.indexOf(';');
        String bundleName = directiveStart < 0 ? symbolicName : symbolicName.substring(0, directiveStart);
        return bundleName.trim();
    }

    private static List<String> splitManifestClauses(String value) {
        List<String> clauses = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            if (ch == '"') {
                quoted = !quoted;
            }
            if (ch == ',' && !quoted) {
                clauses.add(current.toString());
                current.setLength(0);
            } else {
                current.append(ch);
            }
        }
        clauses.add(current.toString());
        return clauses;
    }

    private static String manifestClauseName(String clause) {
        int separator = clause.indexOf(';');
        return separator < 0 ? clause : clause.substring(0, separator);
    }

    private static byte[] relocateTextContent(byte[] content) {
        String relocated = new String(content, StandardCharsets.ISO_8859_1);
        relocated = relocateTextContent(relocated);
        return relocated.getBytes(StandardCharsets.ISO_8859_1);
    }

    private static String relocateTextContent(String content) {
        String relocated = content;
        Map<String, String> protectedValues = new LinkedHashMap<>();
        int protectedIndex = 0;
        for (String excludedPackage : TEXT_RELOCATION_EXCLUDED_PACKAGES) {
            String dottedPlaceholder = "__Astra_RELOCATION_EXCLUDED_" + protectedIndex++ + "__";
            protectedValues.put(dottedPlaceholder, excludedPackage);
            relocated = relocated.replace(excludedPackage, dottedPlaceholder);

            String slashedPackage = excludedPackage.replace('.', '/');
            String slashedPlaceholder = "__Astra_RELOCATION_EXCLUDED_" + protectedIndex++ + "__";
            protectedValues.put(slashedPlaceholder, slashedPackage);
            relocated = relocated.replace(slashedPackage, slashedPlaceholder);
        }
        for (String originalPackage : ORIGINAL_PACKAGES) {
            String targetPackage = relocationTarget(originalPackage);
            relocated = relocated.replace(originalPackage, targetPackage);
            relocated = relocated.replace(originalPackage.replace('.', '/'),
                    targetPackage.replace('.', '/'));
        }
        for (Map.Entry<String, String> protectedValue : protectedValues.entrySet()) {
            relocated = relocated.replace(protectedValue.getKey(), protectedValue.getValue());
        }
        return removeLegacyMBeanServerBuilderOption(relocated);
    }

    private static String removeLegacyMBeanServerBuilderOption(String content) {
        String relocatedClass = "com.astra.enterprise.v3.admin.AppServerMBeanServerBuilder";
        String legacyClass = "com.sun.enterprise.v3.admin.AppServerMBeanServerBuilder";
        return content
                .replace("<jvm-options>-Djavax.management.builder.initial="
                        + relocatedClass + "</jvm-options>", "")
                .replace("<jvm-options>-Djavax.management.builder.initial="
                        + legacyClass + "</jvm-options>", "");
    }

    private static ZipArchiveEntry copyEntry(ZipArchiveEntry source, byte[] content) {
        ZipArchiveEntry target = new ZipArchiveEntry(source.getName());
        target.setTime(source.getTime());
        target.setComment(source.getComment());
        target.setUnixMode(source.getUnixMode());
        target.setMethod(source.getMethod());

        if (source.getMethod() == ZipEntry.STORED) {
            CRC32 crc = new CRC32();
            crc.update(content);
            target.setSize(content.length);
            target.setCompressedSize(content.length);
            target.setCrc(crc.getValue());
        }
        return target;
    }

    private static byte[] readAllBytes(InputStream input) throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        byte[] buffer = new byte[8192];
        int read;
        while ((read = input.read(buffer)) != -1) {
            output.write(buffer, 0, read);
        }
        return output.toByteArray();
    }

    static final class CleanResult {
        private int jarsScanned;
        private int jarsChanged;
        private int jarsRelocated;
        private int entriesRemoved;
        private int distributionEntriesRemoved;
        private int distributionEntriesRelocated;
    }

    private static final class JarCleanResult {
        private final byte[] content;
        private final int entriesRemoved;
        private final boolean changed;
        private final boolean relocated;

        private JarCleanResult(byte[] content, int entriesRemoved, boolean changed, boolean relocated) {
            this.content = content;
            this.entriesRemoved = entriesRemoved;
            this.changed = changed;
            this.relocated = relocated;
        }
    }

    private static final class ShadeResult {
        private final byte[] content;
        private final boolean relocated;

        private ShadeResult(byte[] content, boolean relocated) {
            this.content = content;
            this.relocated = relocated;
        }
    }

    private static final class TextDescriptorResourceTransformer implements ResourceTransformer {
        private final Map<String, byte[]> resources = new LinkedHashMap<>();

        @Override
        public boolean canTransformResource(String resource) {
            String normalized = resource.replace('\\', '/');
            if ("META-INF/MANIFEST.MF".equalsIgnoreCase(normalized)
                    || normalized.startsWith("META-INF/services/")) {
                return false;
            }
            return normalized.startsWith("META-INF/hk2-locator/")
                    || normalized.startsWith("META-INF/inhabitants/")
                    || normalized.startsWith("META-INF/hiddenservices/")
                    || normalized.startsWith("OSGI-INF/")
                    || normalized.endsWith(".bnd")
                    || normalized.endsWith(".cfg")
                    || normalized.endsWith(".config")
                    || normalized.endsWith(".html")
                    || normalized.endsWith(".properties")
                    || normalized.endsWith(".txt")
                    || normalized.endsWith(".xml")
                    || normalized.matches(".*\\.\\d+")
                    || normalized.equals("skip-annotation-class-list");
        }

        @Override
        public void processResource(String resource, InputStream input,
                List<Relocator> relocators) throws IOException {
            String relocatedResource = relocateResourcePath(resource, relocators);
            String content = new String(readAllBytes(input), StandardCharsets.ISO_8859_1);
            content = relocateText(content, relocators);
            resources.put(relocatedResource, content.getBytes(StandardCharsets.ISO_8859_1));
        }

        @Override
        public boolean hasTransformedResource() {
            return !resources.isEmpty();
        }

        @Override
        public void modifyOutputStream(JarOutputStream output) throws IOException {
            for (Map.Entry<String, byte[]> entry : resources.entrySet()) {
                JarEntry jarEntry = new JarEntry(entry.getKey());
                output.putNextEntry(jarEntry);
                output.write(entry.getValue());
                output.closeEntry();
            }
        }

        private static String relocateResourcePath(String resource, List<Relocator> relocators) {
            String relocated = resource;
            for (Relocator relocator : relocators) {
                if (relocator.canRelocatePath(relocated)) {
                    relocated = relocator.relocatePath(relocated);
                }
            }
            return relocated;
        }

        private static String relocateText(String content, List<Relocator> relocators) {
            String relocated = content;
            for (Relocator relocator : relocators) {
                relocated = relocator.applyToSourceContent(relocated);
            }
            return relocateTextContent(relocated);
        }
    }
}
