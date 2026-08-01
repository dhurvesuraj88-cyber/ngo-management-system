package com.ngo.document.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.document.entity.DocumentVersion;
import com.ngo.document.enums.Status;

@Repository
public interface DocumentVersionRepository extends JpaRepository<DocumentVersion, Integer> {

    List<DocumentVersion> findByDocumentDocumentId(Integer documentId);

    Optional<DocumentVersion> findByDocumentDocumentIdAndVersionNumber(
            Integer documentId,
            Integer versionNumber);

    boolean existsByDocumentDocumentIdAndVersionNumber(
            Integer documentId,
            Integer versionNumber);

    List<DocumentVersion> findByStatus(Status status);

    List<DocumentVersion> findByFileNameContainingIgnoreCase(String fileName);

    Optional<DocumentVersion> findTopByDocumentDocumentIdOrderByVersionNumberDesc(
            Integer documentId);
}