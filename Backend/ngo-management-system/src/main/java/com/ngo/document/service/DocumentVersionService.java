package com.ngo.document.service;

import java.util.List;

import com.ngo.document.entity.DocumentVersion;
import com.ngo.document.enums.Status;

public interface DocumentVersionService {

    DocumentVersion createVersion(DocumentVersion version);

    List<DocumentVersion> getAllVersions();

    DocumentVersion getVersionById(Integer versionId);

    DocumentVersion updateVersion(Integer versionId, DocumentVersion version);

    void deleteVersion(Integer versionId);

    List<DocumentVersion> getVersionsByDocument(Integer documentId);

    DocumentVersion getLatestVersion(Integer documentId);

    DocumentVersion getVersionByNumber(Integer documentId,
                                       Integer versionNumber);

    List<DocumentVersion> getVersionsByStatus(Status status);

    List<DocumentVersion> searchVersionsByFileName(String fileName);

    Boolean existsVersion(Integer documentId,
                          Integer versionNumber);

}