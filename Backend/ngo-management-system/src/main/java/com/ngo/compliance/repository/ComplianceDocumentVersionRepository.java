package com.ngo.compliance.repository;

import com.ngo.compliance.entity.ComplianceDocumentVersion;
import com.ngo.compliance.entity.enums.VersionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ComplianceDocumentVersionRepository extends JpaRepository<ComplianceDocumentVersion, Long> {
    List<ComplianceDocumentVersion> findByCompliance_ComplianceIdOrderByVersionNumberDesc(Long complianceId);
    Optional<ComplianceDocumentVersion> findByCompliance_ComplianceIdAndStatus(Long complianceId, VersionStatus status);
    int countByCompliance_ComplianceId(Long complianceId);
}
