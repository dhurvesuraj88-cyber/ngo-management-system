package com.ngo.compliance.service;

import com.ngo.compliance.dto.ComplianceTypeMasterDto;

import java.util.List;

public interface ComplianceTypeMasterService {
    ComplianceTypeMasterDto create(ComplianceTypeMasterDto dto);
    ComplianceTypeMasterDto update(Long id, ComplianceTypeMasterDto dto);
    ComplianceTypeMasterDto getById(Long id);
    List<ComplianceTypeMasterDto> getAll();
    void delete(Long id);
}
