package com.ngo.compliance.service;

import com.ngo.compliance.dto.ComplianceDocumentVersionDto;

import java.util.List;

public interface ComplianceDocumentVersionService {
    /** Uploads a new version: marks any existing ACTIVE version as OLD, saves the new one as ACTIVE. */
    ComplianceDocumentVersionDto uploadNewVersion(ComplianceDocumentVersionDto dto);
    List<ComplianceDocumentVersionDto> getHistory(Long complianceId);
    ComplianceDocumentVersionDto getById(Long versionId);
}
