package com.ngo.donation.storage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Writes generated donation documents (receipts, 80G receipts,
 * certificates) to disk under {@code donation.storage.base-path}, and
 * reads them back for download. A local filesystem is sufficient for
 * this module's needs; swap this component out for an S3/blob-storage
 * client later without touching any of its callers if that becomes
 * necessary.
 */
@Component
public class DonationFileStorageService {

    private final Path basePath;

    public DonationFileStorageService(@Value("${donation.storage.base-path}") String basePathProperty) {
        this.basePath = Paths.get(basePathProperty).toAbsolutePath().normalize();
    }

    /**
     * Persists {@code content} under a sub-folder for the given NGO,
     * returning the path it was written to (also the value stored on
     * the document entity's {@code filePath} column).
     */
    public String store(Long ngoId, String subFolder, String fileName, byte[] content) {

        try {
            Path targetDir = basePath.resolve(String.valueOf(ngoId)).resolve(subFolder);
            Files.createDirectories(targetDir);

            Path targetFile = targetDir.resolve(fileName);
            Files.write(targetFile, content);

            return targetFile.toString();

        } catch (IOException e) {
            throw new java.io.UncheckedIOException("Failed to store generated document: " + fileName, e);
        }
    }

    public byte[] read(String filePath) {

        try {
            return Files.readAllBytes(Paths.get(filePath));
        } catch (IOException e) {
            throw new java.io.UncheckedIOException("Failed to read stored document: " + filePath, e);
        }
    }
}
