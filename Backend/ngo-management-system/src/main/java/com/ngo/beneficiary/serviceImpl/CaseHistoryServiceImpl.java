package com.ngo.beneficiary.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.beneficiary.dto.request.CaseHistoryRequest;
import com.ngo.beneficiary.dto.response.CaseHistoryResponse;
import com.ngo.beneficiary.entity.CaseHistory;
import com.ngo.beneficiary.exception.ResourceNotFoundException;
import com.ngo.beneficiary.repository.CaseHistoryRepository;
import com.ngo.beneficiary.service.CaseHistoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CaseHistoryServiceImpl implements CaseHistoryService {

    private final CaseHistoryRepository repository;

    @Override
    public CaseHistoryResponse createCaseHistory(CaseHistoryRequest request) {
        CaseHistory entity = CaseHistory.builder()
                .beneficiaryId(request.getBeneficiaryId())
                .caseTitle(request.getCaseTitle())
                .caseDescription(request.getCaseDescription())
                .caseDate(request.getCaseDate())
                .caseType(request.getCaseType())
                .caseStatus(request.getCaseStatus())
                .handledBy(request.getHandledBy())
                .remarks(request.getRemarks())
                .build();

        CaseHistory saved = repository.save(entity);
        return mapToResponse(saved);
    }

    @Override
    public CaseHistoryResponse updateCaseHistory(Long id, CaseHistoryRequest request) {
        CaseHistory entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("CaseHistory not found with id: " + id));

        entity.setBeneficiaryId(request.getBeneficiaryId());
        entity.setCaseTitle(request.getCaseTitle());
        entity.setCaseDescription(request.getCaseDescription());
        entity.setCaseDate(request.getCaseDate());
        entity.setCaseType(request.getCaseType());
        entity.setCaseStatus(request.getCaseStatus());
        entity.setHandledBy(request.getHandledBy());
        entity.setRemarks(request.getRemarks());

        CaseHistory updated = repository.save(entity);
        return mapToResponse(updated);
    }

    @Override
    public CaseHistoryResponse getCaseHistoryById(Long id) {
        CaseHistory entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("CaseHistory not found with id: " + id));
        return mapToResponse(entity);
    }

    @Override
    public List<CaseHistoryResponse> getAllCaseHistories() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<CaseHistoryResponse> getCaseHistoriesByBeneficiaryId(Long beneficiaryId) {
        return repository.findByBeneficiaryId(beneficiaryId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteCaseHistory(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("CaseHistory not found with id: " + id);
        }
        repository.deleteById(id);
    }

    private CaseHistoryResponse mapToResponse(CaseHistory entity) {
        return CaseHistoryResponse.builder()
                .caseId(entity.getCaseId())
                .beneficiaryId(entity.getBeneficiaryId())
                .caseTitle(entity.getCaseTitle())
                .caseDescription(entity.getCaseDescription())
                .caseDate(entity.getCaseDate())
                .caseType(entity.getCaseType())
                .caseStatus(entity.getCaseStatus())
                .handledBy(entity.getHandledBy())
                .remarks(entity.getRemarks())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
