package com.ngo.document.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.document.entity.DocumentMaster;
import com.ngo.document.entity.DocumentVersion;
import com.ngo.document.enums.Status;
import com.ngo.document.repository.DocumentMasterRepository;
import com.ngo.document.repository.DocumentVersionRepository;
import com.ngo.document.service.DocumentVersionService;
import com.ngo.exception.DuplicateResourceException;
import com.ngo.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class DocumentVersionServiceImpl implements DocumentVersionService {

    private final DocumentVersionRepository versionRepository;
    private final DocumentMasterRepository documentRepository;

    @Override
    public DocumentVersion createVersion(DocumentVersion version) {

        DocumentMaster document = documentRepository.findById(
                version.getDocument().getDocumentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Document not found"));

        if (versionRepository.existsByDocumentDocumentIdAndVersionNumber(
                document.getDocumentId(),
                version.getVersionNumber())) {

            throw new DuplicateResourceException(
                    "Version already exists.");
        }

        version.setDocument(document);

        return versionRepository.save(version);
    }

    @Override
    public List<DocumentVersion> getAllVersions() {

        return versionRepository.findAll();
    }

    @Override
    public DocumentVersion getVersionById(Integer versionId) {

        return versionRepository.findById(versionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Document Version not found."));
    }

    @Override
    public DocumentVersion updateVersion(Integer versionId,
                                         DocumentVersion version) {

        DocumentVersion existing = getVersionById(versionId);

        DocumentMaster document = documentRepository.findById(
                version.getDocument().getDocumentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Document not found"));

        existing.setDocument(document);
        existing.setVersionNumber(version.getVersionNumber());
        existing.setFileName(version.getFileName());
        existing.setFilePath(version.getFilePath());
        existing.setFileSize(version.getFileSize());
        existing.setFileType(version.getFileType());
        existing.setUploadedBy(version.getUploadedBy());
        existing.setStatus(version.getStatus());

        return versionRepository.save(existing);
    }

    @Override
    public void deleteVersion(Integer versionId) {

        DocumentVersion version = getVersionById(versionId);

        versionRepository.delete(version);
    }

    @Override
    public List<DocumentVersion> getVersionsByDocument(
            Integer documentId) {

        return versionRepository.findByDocumentDocumentId(documentId);
    }

    @Override
    public DocumentVersion getLatestVersion(
            Integer documentId) {

        return versionRepository
                .findTopByDocumentDocumentIdOrderByVersionNumberDesc(
                        documentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Latest version not found."));
    }

    @Override
    public DocumentVersion getVersionByNumber(
            Integer documentId,
            Integer versionNumber) {

        return versionRepository
                .findByDocumentDocumentIdAndVersionNumber(
                        documentId,
                        versionNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Version not found."));
    }

    @Override
    public List<DocumentVersion> getVersionsByStatus(
            Status status) {

        return versionRepository.findByStatus(status);
    }

    @Override
    public List<DocumentVersion> searchVersionsByFileName(
            String fileName) {

        return versionRepository
                .findByFileNameContainingIgnoreCase(fileName);
    }

    @Override
    public Boolean existsVersion(
            Integer documentId,
            Integer versionNumber) {

        return versionRepository
                .existsByDocumentDocumentIdAndVersionNumber(
                        documentId,
                        versionNumber);
    }

}