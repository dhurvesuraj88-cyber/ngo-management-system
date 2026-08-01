package com.ngo.beneficiary.serviceImpl;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.beneficiary.dto.request.BeneficiaryDocumentRequest;
import com.ngo.beneficiary.dto.response.BeneficiaryDocumentResponse;
import com.ngo.beneficiary.entity.BeneficiaryDocument;
import com.ngo.beneficiary.exception.ResourceNotFoundException;
import com.ngo.beneficiary.repository.BeneficiaryDocumentRepository;
import com.ngo.beneficiary.service.BeneficiaryDocumentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BeneficiaryDocumentServiceImpl implements BeneficiaryDocumentService {

    private final BeneficiaryDocumentRepository repository;

    @Override
    public BeneficiaryDocumentResponse createBeneficiaryDocument(BeneficiaryDocumentRequest request) {
        BeneficiaryDocument entity = BeneficiaryDocument.builder()
                .beneficiaryId(request.getBeneficiaryId())
                .documentType(request.getDocumentType())
                .documentNumber(request.getDocumentNumber())
                .documentFilePath(request.getDocumentFilePath())
                .issueDate(request.getIssueDate())
                .expiryDate(request.getExpiryDate())
                .verificationStatus(request.getVerificationStatus())
                .remarks(request.getRemarks())
                .build();

        BeneficiaryDocument saved = repository.save(entity);
        return mapToResponse(saved);
    }

    @Override
    public BeneficiaryDocumentResponse updateBeneficiaryDocument(Long id, BeneficiaryDocumentRequest request) {
        BeneficiaryDocument entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("BeneficiaryDocument not found with id: " + id));

        entity.setBeneficiaryId(request.getBeneficiaryId());
        entity.setDocumentType(request.getDocumentType());
        entity.setDocumentNumber(request.getDocumentNumber());
        entity.setDocumentFilePath(request.getDocumentFilePath());
        entity.setIssueDate(request.getIssueDate());
        entity.setExpiryDate(request.getExpiryDate());
        entity.setVerificationStatus(request.getVerificationStatus());
        entity.setRemarks(request.getRemarks());

        BeneficiaryDocument updated = repository.save(entity);
        return mapToResponse(updated);
    }

    @Override
    public BeneficiaryDocumentResponse getBeneficiaryDocumentById(Long id) {
        BeneficiaryDocument entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("BeneficiaryDocument not found with id: " + id));
        return mapToResponse(entity);
    }

    @Override
    public List<BeneficiaryDocumentResponse> getAllBeneficiaryDocuments() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<BeneficiaryDocumentResponse> getBeneficiaryDocumentsByBeneficiaryId(Long beneficiaryId) {
        return repository.findByBeneficiaryId(beneficiaryId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteBeneficiaryDocument(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("BeneficiaryDocument not found with id: " + id);
        }
        repository.deleteById(id);
    }

    private BeneficiaryDocumentResponse mapToResponse(BeneficiaryDocument entity) {
        return BeneficiaryDocumentResponse.builder()
                .documentId(entity.getDocumentId())
                .beneficiaryId(entity.getBeneficiaryId())
                .documentType(entity.getDocumentType())
                .documentNumber(entity.getDocumentNumber())
                .documentFilePath(entity.getDocumentFilePath())
                .issueDate(entity.getIssueDate())
                .expiryDate(entity.getExpiryDate())
                .verificationStatus(entity.getVerificationStatus())
                .remarks(entity.getRemarks())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
