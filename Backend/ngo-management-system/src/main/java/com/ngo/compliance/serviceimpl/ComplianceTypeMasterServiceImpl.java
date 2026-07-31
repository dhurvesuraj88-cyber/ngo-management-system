package com.ngo.compliance.serviceimpl;

import com.ngo.compliance.dto.ComplianceTypeMasterDto;
import com.ngo.compliance.entity.ComplianceTypeMaster;
import com.ngo.exception.DuplicateResourceException;
import com.ngo.exception.ResourceNotFoundException;
import com.ngo.compliance.repository.ComplianceTypeMasterRepository;
import com.ngo.compliance.service.ComplianceTypeMasterService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ComplianceTypeMasterServiceImpl implements ComplianceTypeMasterService {

    private final ComplianceTypeMasterRepository repository;

    @Override
    public ComplianceTypeMasterDto create(ComplianceTypeMasterDto dto) {
        if (repository.existsByComplianceCode(dto.getComplianceCode())) {
            throw new DuplicateResourceException("Compliance type with code '" + dto.getComplianceCode() + "' already exists");
        }
        ComplianceTypeMaster entity = toEntity(dto);
        entity.setComplianceTypeId(null);
        return toDto(repository.save(entity));
    }

    @Override
    public ComplianceTypeMasterDto update(Long id, ComplianceTypeMasterDto dto) {
        ComplianceTypeMaster entity = repository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("ComplianceType", id));

        entity.setComplianceName(dto.getComplianceName());
        entity.setComplianceCategory(dto.getComplianceCategory());
        entity.setDescription(dto.getDescription());
        if (dto.getMandatoryFlag() != null) entity.setMandatoryFlag(dto.getMandatoryFlag());
        if (dto.getStatus() != null) entity.setStatus(dto.getStatus());

        return toDto(repository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public ComplianceTypeMasterDto getById(Long id) {
        return repository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> ResourceNotFoundException.of("ComplianceType", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ComplianceTypeMasterDto> getAll() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw ResourceNotFoundException.of("ComplianceType", id);
        }
        repository.deleteById(id);
    }

    private ComplianceTypeMaster toEntity(ComplianceTypeMasterDto dto) {
        return ComplianceTypeMaster.builder()
                .complianceTypeId(dto.getComplianceTypeId())
                .complianceCode(dto.getComplianceCode())
                .complianceName(dto.getComplianceName())
                .complianceCategory(dto.getComplianceCategory())
                .description(dto.getDescription())
                .mandatoryFlag(dto.getMandatoryFlag() != null ? dto.getMandatoryFlag() : true)
                .status(dto.getStatus())
                .createdBy(dto.getCreatedBy())
                .build();
    }

    private ComplianceTypeMasterDto toDto(ComplianceTypeMaster e) {
        return ComplianceTypeMasterDto.builder()
                .complianceTypeId(e.getComplianceTypeId())
                .complianceCode(e.getComplianceCode())
                .complianceName(e.getComplianceName())
                .complianceCategory(e.getComplianceCategory())
                .description(e.getDescription())
                .mandatoryFlag(e.getMandatoryFlag())
                .status(e.getStatus())
                .createdBy(e.getCreatedBy())
                .createdDate(e.getCreatedDate())
                .updatedDate(e.getUpdatedDate())
                .build();
    }
}
