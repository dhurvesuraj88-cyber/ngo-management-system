package com.ngo.compliance.serviceimpl;

import com.ngo.compliance.dto.ComplianceMasterDto;
import com.ngo.compliance.entity.ComplianceActivityLog;
import com.ngo.compliance.entity.ComplianceMaster;
import com.ngo.compliance.entity.ComplianceTypeMaster;
import com.ngo.compliance.entity.enums.ComplianceStatus;
import com.ngo.exception.ResourceNotFoundException;
import com.ngo.compliance.repository.ComplianceActivityLogRepository;
import com.ngo.compliance.repository.ComplianceMasterRepository;
import com.ngo.compliance.repository.ComplianceTypeMasterRepository;
import com.ngo.compliance.service.ComplianceMasterService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ComplianceMasterServiceImpl implements ComplianceMasterService {

    private final ComplianceMasterRepository repository;
    private final ComplianceTypeMasterRepository typeRepository;
    private final ComplianceActivityLogRepository activityLogRepository;

    @Override
    public ComplianceMasterDto create(ComplianceMasterDto dto) {
        ComplianceTypeMaster type = typeRepository.findById(dto.getComplianceTypeId())
                .orElseThrow(() -> ResourceNotFoundException.of("ComplianceType", dto.getComplianceTypeId()));

        ComplianceMaster entity = toEntity(dto);
        entity.setComplianceId(null);
        entity.setComplianceType(type);
        if (entity.getComplianceStatus() == null) {
            entity.setComplianceStatus(ComplianceStatus.PENDING);
        }

        ComplianceMaster saved = repository.save(entity);
        logActivity(saved, "CREATED", dto.getCreatedBy(), "Compliance record created: " + saved.getDocumentName());
        return toDto(saved);
    }

    @Override
    public ComplianceMasterDto update(Long id, ComplianceMasterDto dto) {
        ComplianceMaster entity = repository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Compliance", id));

        if (dto.getComplianceTypeId() != null &&
                !dto.getComplianceTypeId().equals(entity.getComplianceType().getComplianceTypeId())) {
            ComplianceTypeMaster type = typeRepository.findById(dto.getComplianceTypeId())
                    .orElseThrow(() -> ResourceNotFoundException.of("ComplianceType", dto.getComplianceTypeId()));
            entity.setComplianceType(type);
        }

        entity.setDocumentName(dto.getDocumentName());
        entity.setDocumentNumber(dto.getDocumentNumber());
        entity.setIssuingAuthority(dto.getIssuingAuthority());
        entity.setIssueDate(dto.getIssueDate());
        entity.setExpiryDate(dto.getExpiryDate());
        entity.setRenewalRequired(dto.getRenewalRequired());
        entity.setRenewalFrequency(dto.getRenewalFrequency());
        entity.setRemarks(dto.getRemarks());
        if (dto.getComplianceStatus() != null) {
            entity.setComplianceStatus(dto.getComplianceStatus());
        }
        if (dto.getFileName() != null) entity.setFileName(dto.getFileName());
        if (dto.getFilePath() != null) entity.setFilePath(dto.getFilePath());
        if (dto.getFileType() != null) entity.setFileType(dto.getFileType());
        if (dto.getFileSize() != null) entity.setFileSize(dto.getFileSize());

        ComplianceMaster saved = repository.save(entity);
        logActivity(saved, "UPDATED", dto.getCreatedBy(), "Compliance record updated: " + saved.getDocumentName());
        return toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ComplianceMasterDto getById(Long id) {
        return repository.findById(id).map(this::toDto)
                .orElseThrow(() -> ResourceNotFoundException.of("Compliance", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ComplianceMasterDto> getAll() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ComplianceMasterDto> getByStatus(ComplianceStatus status) {
        return repository.findByComplianceStatus(status).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ComplianceMasterDto> getByType(Long complianceTypeId) {
        return repository.findByComplianceType_ComplianceTypeId(complianceTypeId)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ComplianceMasterDto> getExpiringInDays(int days) {
        LocalDate today = LocalDate.now();
        return repository.findExpiringBetween(today, today.plusDays(days))
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        ComplianceMaster entity = repository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Compliance", id));
        repository.delete(entity);
    }

    /**
     * Scans for records whose expiry_date has passed but status is not yet EXPIRED,
     * and flips them. Intended to be called by a scheduled job as well as on-demand.
     */
    @Override
    public int refreshExpiredStatuses() {
        LocalDate today = LocalDate.now();
        List<ComplianceMaster> newlyExpired = repository.findNewlyExpired(today);
        for (ComplianceMaster c : newlyExpired) {
            c.setComplianceStatus(ComplianceStatus.EXPIRED);
            repository.save(c);
            logActivity(c, "AUTO_EXPIRED", "SYSTEM", "Marked expired automatically on " + today);
        }
        return newlyExpired.size();
    }

    private void logActivity(ComplianceMaster compliance, String actionType, String performedBy, String description) {
        ComplianceActivityLog log = ComplianceActivityLog.builder()
                .compliance(compliance)
                .actionType(actionType)
                .performedBy(performedBy)
                .description(description)
                .build();
        activityLogRepository.save(log);
    }

    private ComplianceMaster toEntity(ComplianceMasterDto dto) {
        return ComplianceMaster.builder()
                .complianceId(dto.getComplianceId())
                .documentName(dto.getDocumentName())
                .documentNumber(dto.getDocumentNumber())
                .issuingAuthority(dto.getIssuingAuthority())
                .issueDate(dto.getIssueDate())
                .expiryDate(dto.getExpiryDate())
                .renewalRequired(dto.getRenewalRequired())
                .renewalFrequency(dto.getRenewalFrequency())
                .fileName(dto.getFileName())
                .filePath(dto.getFilePath())
                .fileType(dto.getFileType())
                .fileSize(dto.getFileSize())
                .complianceStatus(dto.getComplianceStatus())
                .remarks(dto.getRemarks())
                .createdBy(dto.getCreatedBy())
                .build();
    }

    private ComplianceMasterDto toDto(ComplianceMaster e) {
        return ComplianceMasterDto.builder()
                .complianceId(e.getComplianceId())
                .complianceTypeId(e.getComplianceType() != null ? e.getComplianceType().getComplianceTypeId() : null)
                .complianceTypeName(e.getComplianceType() != null ? e.getComplianceType().getComplianceName() : null)
                .documentName(e.getDocumentName())
                .documentNumber(e.getDocumentNumber())
                .issuingAuthority(e.getIssuingAuthority())
                .issueDate(e.getIssueDate())
                .expiryDate(e.getExpiryDate())
                .renewalRequired(e.getRenewalRequired())
                .renewalFrequency(e.getRenewalFrequency())
                .fileName(e.getFileName())
                .filePath(e.getFilePath())
                .fileType(e.getFileType())
                .fileSize(e.getFileSize())
                .complianceStatus(e.getComplianceStatus())
                .remarks(e.getRemarks())
                .approvedBy(e.getApprovedBy())
                .approvalDate(e.getApprovalDate())
                .createdBy(e.getCreatedBy())
                .createdDate(e.getCreatedDate())
                .updatedDate(e.getUpdatedDate())
                .build();
    }
}
