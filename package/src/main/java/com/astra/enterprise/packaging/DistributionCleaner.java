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
import java.util.Enumeration;
import java.util.Locale;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;

import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipArchiveInputStream;
import org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream;
import org.apache.commons.compress.archivers.zip.ZipFile;
import org.apache.commons.compress.archivers.zip.Zip64Mode;

/**
 * Removes Maven metadata directories from every JAR in an ALX distribution.
 */
public final class DistributionCleaner {

    private static final String MAVEN_METADATA_PREFIX = "META-INF/maven/";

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
        target.setExtra(source.getExtra());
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
