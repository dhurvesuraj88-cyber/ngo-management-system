package com.ngo.beneficiary.serviceImpl;
 
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.beneficiary.dto.request.EducationDetailsRequest;
import com.ngo.beneficiary.dto.response.EducationDetailsResponse;
import com.ngo.beneficiary.entity.EducationDetails;
import com.ngo.beneficiary.exception.ResourceNotFoundException;
import com.ngo.beneficiary.repository.EducationDetailsRepository;
import com.ngo.beneficiary.service.EducationDetailsService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EducationDetailsServiceImpl implements EducationDetailsService {

    private final EducationDetailsRepository repository;

    @Override
    public EducationDetailsResponse createEducationDetails(EducationDetailsRequest request) {
        EducationDetails entity = EducationDetails.builder()
                .beneficiaryId(request.getBeneficiaryId())
                .qualification(request.getQualification())
                .institutionName(request.getInstitutionName())
                .fieldOfStudy(request.getFieldOfStudy())
                .yearOfCompletion(request.getYearOfCompletion())
                .currentlyStudying(request.getCurrentlyStudying())
                .educationStatus(request.getEducationStatus())
                .remarks(request.getRemarks())
                .build();

        EducationDetails saved = repository.save(entity);
        return mapToResponse(saved);
    }

    @Override
    public EducationDetailsResponse updateEducationDetails(Long id, EducationDetailsRequest request) {
        EducationDetails entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("EducationDetails not found with id: " + id));

        entity.setBeneficiaryId(request.getBeneficiaryId());
        entity.setQualification(request.getQualification());
        entity.setInstitutionName(request.getInstitutionName());
        entity.setFieldOfStudy(request.getFieldOfStudy());
        entity.setYearOfCompletion(request.getYearOfCompletion());
        entity.setCurrentlyStudying(request.getCurrentlyStudying());
        entity.setEducationStatus(request.getEducationStatus());
        entity.setRemarks(request.getRemarks());

        EducationDetails updated = repository.save(entity);
        return mapToResponse(updated);
    }

    @Override
    public EducationDetailsResponse getEducationDetailsById(Long id) {
        EducationDetails entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("EducationDetails not found with id: " + id));
        return mapToResponse(entity);
    }

    @Override
    public List<EducationDetailsResponse> getAllEducationDetailss() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<EducationDetailsResponse> getEducationDetailssByBeneficiaryId(Long beneficiaryId) {
        return repository.findByBeneficiaryId(beneficiaryId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteEducationDetails(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("EducationDetails not found with id: " + id);
        }
        repository.deleteById(id);
    }

    private EducationDetailsResponse mapToResponse(EducationDetails entity) {
        return EducationDetailsResponse.builder()
                .educationId(entity.getEducationId())
                .beneficiaryId(entity.getBeneficiaryId())
                .qualification(entity.getQualification())
                .institutionName(entity.getInstitutionName())
                .fieldOfStudy(entity.getFieldOfStudy())
                .yearOfCompletion(entity.getYearOfCompletion())
                .currentlyStudying(entity.getCurrentlyStudying())
                .educationStatus(entity.getEducationStatus())
                .remarks(entity.getRemarks())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
