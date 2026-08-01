package com.ngo.beneficiary.serviceImpl;

 
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.beneficiary.dto.request.SupportHistoryRequest;
import com.ngo.beneficiary.dto.response.SupportHistoryResponse;
import com.ngo.beneficiary.entity.SupportHistory;
import com.ngo.beneficiary.exception.ResourceNotFoundException;
import com.ngo.beneficiary.repository.SupportHistoryRepository;
import com.ngo.beneficiary.service.SupportHistoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SupportHistoryServiceImpl implements SupportHistoryService {

    private final SupportHistoryRepository repository;

    @Override
    public SupportHistoryResponse createSupportHistory(SupportHistoryRequest request) {
        SupportHistory entity = SupportHistory.builder()
                .beneficiaryId(request.getBeneficiaryId())
                .supportType(request.getSupportType())
                .supportDate(request.getSupportDate())
                .amount(request.getAmount())
                .description(request.getDescription())
                .providedBy(request.getProvidedBy())
                .supportStatus(request.getSupportStatus())
                .remarks(request.getRemarks())
                .build();

        SupportHistory saved = repository.save(entity);
        return mapToResponse(saved);
    }

    @Override
    public SupportHistoryResponse updateSupportHistory(Long id, SupportHistoryRequest request) {
        SupportHistory entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SupportHistory not found with id: " + id));

        entity.setBeneficiaryId(request.getBeneficiaryId());
        entity.setSupportType(request.getSupportType());
        entity.setSupportDate(request.getSupportDate());
        entity.setAmount(request.getAmount());
        entity.setDescription(request.getDescription());
        entity.setProvidedBy(request.getProvidedBy());
        entity.setSupportStatus(request.getSupportStatus());
        entity.setRemarks(request.getRemarks());

        SupportHistory updated = repository.save(entity);
        return mapToResponse(updated);
    }

    @Override
    public SupportHistoryResponse getSupportHistoryById(Long id) {
        SupportHistory entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SupportHistory not found with id: " + id));
        return mapToResponse(entity);
    }

    @Override
    public List<SupportHistoryResponse> getAllSupportHistories() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<SupportHistoryResponse> getSupportHistoriesByBeneficiaryId(Long beneficiaryId) {
        return repository.findByBeneficiaryId(beneficiaryId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteSupportHistory(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("SupportHistory not found with id: " + id);
        }
        repository.deleteById(id);
    }

    private SupportHistoryResponse mapToResponse(SupportHistory entity) {
        return SupportHistoryResponse.builder()
                .supportId(entity.getSupportId())
                .beneficiaryId(entity.getBeneficiaryId())
                .supportType(entity.getSupportType())
                .supportDate(entity.getSupportDate())
                .amount(entity.getAmount())
                .description(entity.getDescription())
                .providedBy(entity.getProvidedBy())
                .supportStatus(entity.getSupportStatus())
                .remarks(entity.getRemarks())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
