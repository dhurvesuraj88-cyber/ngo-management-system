package com.ngo.compliance.service;

import com.ngo.compliance.dto.AnnualReportMasterDto;

import java.util.List;

public interface AnnualReportMasterService {
    AnnualReportMasterDto create(AnnualReportMasterDto dto);
    AnnualReportMasterDto update(Long id, AnnualReportMasterDto dto);
    AnnualReportMasterDto getById(Long id);
    List<AnnualReportMasterDto> getAll();
    void delete(Long id);
}
