package com.ngo.compliance.serviceimpl;

import com.ngo.compliance.dto.AuditReportMasterDto;
import com.ngo.compliance.entity.AuditReportMaster;
import com.ngo.compliance.entity.ComplianceMaster;

import com.ngo.compliance.repository.AuditReportMasterRepository;
import com.ngo.compliance.repository.ComplianceMasterRepository;
import com.ngo.compliance.service.AuditReportMasterService;
import com.ngo.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AuditReportMasterServiceImpl implements AuditReportMasterService {

    private final AuditReportMasterRepository repository;
    private final ComplianceMasterRepository complianceMasterRepository;

    @Override
    public AuditReportMasterDto create(AuditReportMasterDto dto) {
        ComplianceMaster compliance = complianceMasterRepository.findById(dto.getComplianceId())
                .orElseThrow(() -> ResourceNotFoundException.of("Compliance", dto.getComplianceId()));
        AuditReportMaster entity = toEntity(dto);
        entity.setAuditId(null);
        entity.setCompliance(compliance);
        return toDto(repository.save(entity));
    }

    @Override
    public AuditReportMasterDto update(Long id, AuditReportMasterDto dto) {
        AuditReportMaster entity = repository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("AuditReport", id));
        entity.setFinancialYear(dto.getFinancialYear());
        entity.setAuditorName(dto.getAuditorName());
        entity.setAuditorRegistrationNo(dto.getAuditorRegistrationNo());
        entity.setAuditStartDate(dto.getAuditStartDate());
        entity.setAuditEndDate(dto.getAuditEndDate());
        if (dto.getAuditStatus() != null) entity.setAuditStatus(dto.getAuditStatus());
        entity.setAuditFindings(dto.getAuditFindings());
        entity.setRecommendation(dto.getRecommendation());
        if (dto.getReportFile() != null) entity.setReportFile(dto.getReportFile());
        return toDto(repository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public AuditReportMasterDto getById(Long id) {
        return repository.findById(id).map(this::toDto)
                .orElseThrow(() -> ResourceNotFoundException.of("AuditReport", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditReportMasterDto> getByCompliance(Long complianceId) {
        return repository.findByCompliance_ComplianceId(complianceId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditReportMasterDto> getAll() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw ResourceNotFoundException.of("AuditReport", id);
        }
        repository.deleteById(id);
    }

    private AuditReportMaster toEntity(AuditReportMasterDto dto) {
        return AuditReportMaster.builder()
                .auditId(dto.getAuditId())
                .financialYear(dto.getFinancialYear())
                .auditorName(dto.getAuditorName())
                .auditorRegistrationNo(dto.getAuditorRegistrationNo())
                .auditStartDate(dto.getAuditStartDate())
                .auditEndDate(dto.getAuditEndDate())
                .auditStatus(dto.getAuditStatus())
                .auditFindings(dto.getAuditFindings())
                .recommendation(dto.getRecommendation())
                .reportFile(dto.getReportFile())
                .build();
    }

    private AuditReportMasterDto toDto(AuditReportMaster e) {
        return AuditReportMasterDto.builder()
                .auditId(e.getAuditId())
                .complianceId(e.getCompliance().getComplianceId())
                .financialYear(e.getFinancialYear())
                .auditorName(e.getAuditorName())
                .auditorRegistrationNo(e.getAuditorRegistrationNo())
                .auditStartDate(e.getAuditStartDate())
                .auditEndDate(e.getAuditEndDate())
                .auditStatus(e.getAuditStatus())
                .auditFindings(e.getAuditFindings())
                .recommendation(e.getRecommendation())
                .reportFile(e.getReportFile())
                .build();
    }
}
