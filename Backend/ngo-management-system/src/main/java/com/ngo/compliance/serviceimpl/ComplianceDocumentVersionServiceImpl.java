package com.ngo.compliance.serviceimpl;

import com.ngo.compliance.dto.ComplianceDocumentVersionDto;
import com.ngo.compliance.entity.ComplianceActivityLog;
import com.ngo.compliance.entity.ComplianceDocumentVersion;
import com.ngo.compliance.entity.ComplianceMaster;
import com.ngo.compliance.entity.enums.VersionStatus;
import com.ngo.exception.ResourceNotFoundException;
import com.ngo.compliance.repository.ComplianceActivityLogRepository;
import com.ngo.compliance.repository.ComplianceDocumentVersionRepository;
import com.ngo.compliance.repository.ComplianceMasterRepository;
import com.ngo.compliance.service.ComplianceDocumentVersionService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ComplianceDocumentVersionServiceImpl implements ComplianceDocumentVersionService {

    private final ComplianceDocumentVersionRepository repository;
    private final ComplianceMasterRepository complianceMasterRepository;
    private final ComplianceActivityLogRepository activityLogRepository;

    @Override
    public ComplianceDocumentVersionDto uploadNewVersion(ComplianceDocumentVersionDto dto) {
        ComplianceMaster compliance = complianceMasterRepository.findById(dto.getComplianceId())
                .orElseThrow(() -> ResourceNotFoundException.of("Compliance", dto.getComplianceId()));

        // Demote current active version to OLD, if present
        Optional<ComplianceDocumentVersion> currentActive =
                repository.findByCompliance_ComplianceIdAndStatus(dto.getComplianceId(), VersionStatus.ACTIVE);
        currentActive.ifPresent(v -> {
            v.setStatus(VersionStatus.OLD);
            repository.save(v);
        });

        int nextVersionNumber = repository.countByCompliance_ComplianceId(dto.getComplianceId()) + 1;

        ComplianceDocumentVersion newVersion = ComplianceDocumentVersion.builder()
                .compliance(compliance)
                .versionNumber(nextVersionNumber)
                .fileName(dto.getFileName())
                .filePath(dto.getFilePath())
                .uploadedBy(dto.getUploadedBy())
                .remarks(dto.getRemarks())
                .status(VersionStatus.ACTIVE)
                .build();

        ComplianceDocumentVersion saved = repository.save(newVersion);

        // Keep compliance_master's file pointer in sync with the latest active version
        compliance.setFileName(saved.getFileName());
        compliance.setFilePath(saved.getFilePath());
        complianceMasterRepository.save(compliance);

        activityLogRepository.save(ComplianceActivityLog.builder()
                .compliance(compliance)
                .actionType("VERSION_UPLOADED")
                .performedBy(dto.getUploadedBy())
                .description("Uploaded version v" + nextVersionNumber + ": " + saved.getFileName())
                .build());

        return toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ComplianceDocumentVersionDto> getHistory(Long complianceId) {
        return repository.findByCompliance_ComplianceIdOrderByVersionNumberDesc(complianceId)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ComplianceDocumentVersionDto getById(Long versionId) {
        return repository.findById(versionId).map(this::toDto)
                .orElseThrow(() -> ResourceNotFoundException.of("ComplianceDocumentVersion", versionId));
    }

    private ComplianceDocumentVersionDto toDto(ComplianceDocumentVersion e) {
        return ComplianceDocumentVersionDto.builder()
                .versionId(e.getVersionId())
                .complianceId(e.getCompliance().getComplianceId())
                .versionNumber(e.getVersionNumber())
                .fileName(e.getFileName())
                .filePath(e.getFilePath())
                .uploadedBy(e.getUploadedBy())
                .uploadedDate(e.getUploadedDate())
                .remarks(e.getRemarks())
                .status(e.getStatus())
                .build();
    }
}
