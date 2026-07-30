package com.ngo.compliance.service;

import com.ngo.compliance.dto.AuditReportMasterDto;

import java.util.List;

public interface AuditReportMasterService {
    AuditReportMasterDto create(AuditReportMasterDto dto);
    AuditReportMasterDto update(Long id, AuditReportMasterDto dto);
    AuditReportMasterDto getById(Long id);
    List<AuditReportMasterDto> getByCompliance(Long complianceId);
    List<AuditReportMasterDto> getAll();
    void delete(Long id);
}
