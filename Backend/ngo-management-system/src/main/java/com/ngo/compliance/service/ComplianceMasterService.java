package com.ngo.compliance.service;

import com.ngo.compliance.dto.ComplianceMasterDto;
import com.ngo.compliance.entity.enums.ComplianceStatus;

import java.util.List;

public interface ComplianceMasterService {
    ComplianceMasterDto create(ComplianceMasterDto dto);
    ComplianceMasterDto update(Long id, ComplianceMasterDto dto);
    ComplianceMasterDto getById(Long id);
    List<ComplianceMasterDto> getAll();
    List<ComplianceMasterDto> getByStatus(ComplianceStatus status);
    List<ComplianceMasterDto> getByType(Long complianceTypeId);
    List<ComplianceMasterDto> getExpiringInDays(int days);
    void delete(Long id);
    int refreshExpiredStatuses();
}
