package com.ngo.compliance.serviceimpl;

import com.ngo.compliance.dto.AnnualReportMasterDto;
import com.ngo.compliance.entity.AnnualReportMaster;

import com.ngo.compliance.repository.AnnualReportMasterRepository;
import com.ngo.compliance.service.AnnualReportMasterService;
import com.ngo.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AnnualReportMasterServiceImpl implements AnnualReportMasterService {

    private final AnnualReportMasterRepository repository;

    @Override
    public AnnualReportMasterDto create(AnnualReportMasterDto dto) {
        AnnualReportMaster entity = toEntity(dto);
        entity.setAnnualReportId(null);
        return toDto(repository.save(entity));
    }

    @Override
    public AnnualReportMasterDto update(Long id, AnnualReportMasterDto dto) {
        AnnualReportMaster entity = repository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("AnnualReport", id));
        entity.setFinancialYear(dto.getFinancialYear());
        entity.setReportTitle(dto.getReportTitle());
        entity.setPublishedDate(dto.getPublishedDate());
        entity.setPreparedBy(dto.getPreparedBy());
        entity.setApprovedBy(dto.getApprovedBy());
        if (dto.getReportFilePath() != null) entity.setReportFilePath(dto.getReportFilePath());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());
        entity.setRemarks(dto.getRemarks());
        return toDto(repository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public AnnualReportMasterDto getById(Long id) {
        return repository.findById(id).map(this::toDto)
                .orElseThrow(() -> ResourceNotFoundException.of("AnnualReport", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AnnualReportMasterDto> getAll() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw ResourceNotFoundException.of("AnnualReport", id);
        }
        repository.deleteById(id);
    }

    private AnnualReportMaster toEntity(AnnualReportMasterDto dto) {
        return AnnualReportMaster.builder()
                .annualReportId(dto.getAnnualReportId())
                .financialYear(dto.getFinancialYear())
                .reportTitle(dto.getReportTitle())
                .publishedDate(dto.getPublishedDate())
                .preparedBy(dto.getPreparedBy())
                .approvedBy(dto.getApprovedBy())
                .reportFilePath(dto.getReportFilePath())
                .status(dto.getStatus())
                .remarks(dto.getRemarks())
                .build();
    }

    private AnnualReportMasterDto toDto(AnnualReportMaster e) {
        return AnnualReportMasterDto.builder()
                .annualReportId(e.getAnnualReportId())
                .financialYear(e.getFinancialYear())
                .reportTitle(e.getReportTitle())
                .publishedDate(e.getPublishedDate())
                .preparedBy(e.getPreparedBy())
                .approvedBy(e.getApprovedBy())
                .reportFilePath(e.getReportFilePath())
                .status(e.getStatus())
                .remarks(e.getRemarks())
                .build();
    }
}
