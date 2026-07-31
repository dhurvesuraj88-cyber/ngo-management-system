package com.ngo.beneficiary.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.beneficiary.dto.request.FinancialStatusRequest;
import com.ngo.beneficiary.dto.response.FinancialStatusResponse;
import com.ngo.beneficiary.entity.FinancialStatus;
import com.ngo.beneficiary.exception.ResourceNotFoundException;
import com.ngo.beneficiary.repository.FinancialStatusRepository;
import com.ngo.beneficiary.service.FinancialStatusService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FinancialStatusServiceImpl implements FinancialStatusService {

    private final FinancialStatusRepository repository;

    @Override
    public FinancialStatusResponse createFinancialStatus(FinancialStatusRequest request) {
        FinancialStatus entity = FinancialStatus.builder()
                .beneficiaryId(request.getBeneficiaryId())
                .monthlyIncome(request.getMonthlyIncome())
                .incomeSource(request.getIncomeSource())
                .employmentStatus(request.getEmploymentStatus())
                .bankAccountAvailable(request.getBankAccountAvailable())
                .bankName(request.getBankName())
                .accountNumber(request.getAccountNumber())
                .ifscCode(request.getIfscCode())
                .governmentSchemeBenefits(request.getGovernmentSchemeBenefits())
                .povertyLevel(request.getPovertyLevel())
                .remarks(request.getRemarks())
                .build();

        FinancialStatus saved = repository.save(entity);
        return mapToResponse(saved);
    }

    @Override
    public FinancialStatusResponse updateFinancialStatus(Long id, FinancialStatusRequest request) {
        FinancialStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FinancialStatus not found with id: " + id));

        entity.setBeneficiaryId(request.getBeneficiaryId());
        entity.setMonthlyIncome(request.getMonthlyIncome());
        entity.setIncomeSource(request.getIncomeSource());
        entity.setEmploymentStatus(request.getEmploymentStatus());
        entity.setBankAccountAvailable(request.getBankAccountAvailable());
        entity.setBankName(request.getBankName());
        entity.setAccountNumber(request.getAccountNumber());
        entity.setIfscCode(request.getIfscCode());
        entity.setGovernmentSchemeBenefits(request.getGovernmentSchemeBenefits());
        entity.setPovertyLevel(request.getPovertyLevel());
        entity.setRemarks(request.getRemarks());

        FinancialStatus updated = repository.save(entity);
        return mapToResponse(updated);
    }

    @Override
    public FinancialStatusResponse getFinancialStatusById(Long id) {
        FinancialStatus entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FinancialStatus not found with id: " + id));
        return mapToResponse(entity);
    }

    @Override
    public List<FinancialStatusResponse> getAllFinancialStatuss() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<FinancialStatusResponse> getFinancialStatussByBeneficiaryId(Long beneficiaryId) {
        return repository.findByBeneficiaryId(beneficiaryId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteFinancialStatus(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("FinancialStatus not found with id: " + id);
        }
        repository.deleteById(id);
    }

    private FinancialStatusResponse mapToResponse(FinancialStatus entity) {
        return FinancialStatusResponse.builder()
                .financialId(entity.getFinancialId())
                .beneficiaryId(entity.getBeneficiaryId())
                .monthlyIncome(entity.getMonthlyIncome())
                .incomeSource(entity.getIncomeSource())
                .employmentStatus(entity.getEmploymentStatus())
                .bankAccountAvailable(entity.getBankAccountAvailable())
                .bankName(entity.getBankName())
                .accountNumber(entity.getAccountNumber())
                .ifscCode(entity.getIfscCode())
                .governmentSchemeBenefits(entity.getGovernmentSchemeBenefits())
                .povertyLevel(entity.getPovertyLevel())
                .remarks(entity.getRemarks())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
