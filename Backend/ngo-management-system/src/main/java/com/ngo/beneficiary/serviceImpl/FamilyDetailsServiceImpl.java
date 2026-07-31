package com.ngo.beneficiary.serviceImpl;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.beneficiary.dto.request.FamilyDetailsRequest;
import com.ngo.beneficiary.dto.response.FamilyDetailsResponse;
import com.ngo.beneficiary.entity.FamilyDetails;
import com.ngo.beneficiary.exception.ResourceNotFoundException;
import com.ngo.beneficiary.repository.FamilyDetailsRepository;
import com.ngo.beneficiary.service.FamilyDetailsService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FamilyDetailsServiceImpl implements FamilyDetailsService {

    private final FamilyDetailsRepository repository;

    @Override
    public FamilyDetailsResponse createFamilyDetails(FamilyDetailsRequest request) {
        FamilyDetails entity = FamilyDetails.builder()
                .beneficiaryId(request.getBeneficiaryId())
                .familyMemberName(request.getFamilyMemberName())
                .relation(request.getRelation())
                .age(request.getAge())
                .gender(request.getGender())
                .occupation(request.getOccupation())
                .contactNumber(request.getContactNumber())
                .dependentStatus(request.getDependentStatus())
                .remarks(request.getRemarks())
                .build();

        FamilyDetails saved = repository.save(entity);
        return mapToResponse(saved);
    }

    @Override
    public FamilyDetailsResponse updateFamilyDetails(Long id, FamilyDetailsRequest request) {
        FamilyDetails entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FamilyDetails not found with id: " + id));

        entity.setBeneficiaryId(request.getBeneficiaryId());
        entity.setFamilyMemberName(request.getFamilyMemberName());
        entity.setRelation(request.getRelation());
        entity.setAge(request.getAge());
        entity.setGender(request.getGender());
        entity.setOccupation(request.getOccupation());
        entity.setContactNumber(request.getContactNumber());
        entity.setDependentStatus(request.getDependentStatus());
        entity.setRemarks(request.getRemarks());

        FamilyDetails updated = repository.save(entity);
        return mapToResponse(updated);
    }

    @Override
    public FamilyDetailsResponse getFamilyDetailsById(Long id) {
        FamilyDetails entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FamilyDetails not found with id: " + id));
        return mapToResponse(entity);
    }

    @Override
    public List<FamilyDetailsResponse> getAllFamilyDetailss() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<FamilyDetailsResponse> getFamilyDetailssByBeneficiaryId(Long beneficiaryId) {
        return repository.findByBeneficiaryId(beneficiaryId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteFamilyDetails(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("FamilyDetails not found with id: " + id);
        }
        repository.deleteById(id);
    }

    private FamilyDetailsResponse mapToResponse(FamilyDetails entity) {
        return FamilyDetailsResponse.builder()
                .familyId(entity.getFamilyId())
                .beneficiaryId(entity.getBeneficiaryId())
                .familyMemberName(entity.getFamilyMemberName())
                .relation(entity.getRelation())
                .age(entity.getAge())
                .gender(entity.getGender())
                .occupation(entity.getOccupation())
                .contactNumber(entity.getContactNumber())
                .dependentStatus(entity.getDependentStatus())
                .remarks(entity.getRemarks())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
