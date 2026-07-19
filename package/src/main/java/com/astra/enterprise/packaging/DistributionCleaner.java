/*
 * Copyright (c) 2026 AnLingXin Corporation. All rights reserved.
 */

package com.astra.enterprise.packaging;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;

import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipArchiveInputStream;
import org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream;
import org.apache.commons.compress.archivers.zip.ZipFile;
import org.apache.commons.compress.archivers.zip.Zip64Mode;

/**
 * Removes unused distribution files and Maven metadata from an ALX distribution.
 */
public final class DistributionCleaner {

    private static final String MAVEN_METADATA_PREFIX = "META-INF/maven/";
    private static final Set<String> UNUSED_FILES = new HashSet<>(Arrays.asList(
            "README.txt"));
    private static final String[] UNUSED_DIRECTORIES = {
        "META-INF/",
        "as/docs/",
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
        System.out.println("META-INF/maven entries removed: " + result.entriesRemoved);
        System.out.println("Unused distribution entries removed: "
                + result.distributionEntriesRemoved);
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
                    JarCleanResult jarResult = cleanJar(content);
                    content = jarResult.content;
                    if (jarResult.entriesRemoved > 0) {
                        result.jarsChanged++;
                        result.entriesRemoved += jarResult.entriesRemoved;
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

    private static JarCleanResult cleanJar(byte[] sourceJar) throws IOException {
        ByteArrayOutputStream cleanedJar = new ByteArrayOutputStream(sourceJar.length);
        int entriesRemoved = 0;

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

                ZipArchiveEntry targetEntry = copyEntry(sourceEntry, content);
                target.putArchiveEntry(targetEntry);
                target.write(content);
                target.closeArchiveEntry();
            }
        }

        return entriesRemoved == 0
                ? new JarCleanResult(sourceJar, 0)
                : new JarCleanResult(cleanedJar.toByteArray(), entriesRemoved);
    }

    private static boolean isMavenMetadata(String entryName) {
        String normalized = entryName.replace('\\', '/');
        return normalized.equals("META-INF/maven")
                || normalized.startsWith(MAVEN_METADATA_PREFIX);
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
        private int entriesRemoved;
        private int distributionEntriesRemoved;
    }

    private static final class JarCleanResult {
        private final byte[] content;
        private final int entriesRemoved;

        private JarCleanResult(byte[] content, int entriesRemoved) {
            this.content = content;
            this.entriesRemoved = entriesRemoved;
        }
    }
}
