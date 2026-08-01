package com.ngo.beneficiary.serviceImpl;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.beneficiary.dto.request.HealthInformationRequest;
import com.ngo.beneficiary.dto.response.HealthInformationResponse;
import com.ngo.beneficiary.entity.HealthInformation;
import com.ngo.beneficiary.exception.ResourceNotFoundException;
import com.ngo.beneficiary.repository.HealthInformationRepository;
import com.ngo.beneficiary.service.HealthInformationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HealthInformationServiceImpl implements HealthInformationService {

    private final HealthInformationRepository repository;

    @Override
    public HealthInformationResponse createHealthInformation(HealthInformationRequest request) {
        HealthInformation entity = HealthInformation.builder()
                .beneficiaryId(request.getBeneficiaryId())
                .bloodGroup(request.getBloodGroup())
                .heightCm(request.getHeightCm())
                .weightKg(request.getWeightKg())
                .hasDisability(request.getHasDisability())
                .disabilityType(request.getDisabilityType())
                .chronicIllness(request.getChronicIllness())
                .currentMedications(request.getCurrentMedications())
                .doctorName(request.getDoctorName())
                .lastCheckupDate(request.getLastCheckupDate())
                .healthStatus(request.getHealthStatus())
                .remarks(request.getRemarks())
                .build();

        HealthInformation saved = repository.save(entity);
        return mapToResponse(saved);
    }

    @Override
    public HealthInformationResponse updateHealthInformation(Long id, HealthInformationRequest request) {
        HealthInformation entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("HealthInformation not found with id: " + id));

        entity.setBeneficiaryId(request.getBeneficiaryId());
        entity.setBloodGroup(request.getBloodGroup());
        entity.setHeightCm(request.getHeightCm());
        entity.setWeightKg(request.getWeightKg());
        entity.setHasDisability(request.getHasDisability());
        entity.setDisabilityType(request.getDisabilityType());
        entity.setChronicIllness(request.getChronicIllness());
        entity.setCurrentMedications(request.getCurrentMedications());
        entity.setDoctorName(request.getDoctorName());
        entity.setLastCheckupDate(request.getLastCheckupDate());
        entity.setHealthStatus(request.getHealthStatus());
        entity.setRemarks(request.getRemarks());

        HealthInformation updated = repository.save(entity);
        return mapToResponse(updated);
    }

    @Override
    public HealthInformationResponse getHealthInformationById(Long id) {
        HealthInformation entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("HealthInformation not found with id: " + id));
        return mapToResponse(entity);
    }

    @Override
    public List<HealthInformationResponse> getAllHealthInformations() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<HealthInformationResponse> getHealthInformationsByBeneficiaryId(Long beneficiaryId) {
        return repository.findByBeneficiaryId(beneficiaryId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteHealthInformation(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("HealthInformation not found with id: " + id);
        }
        repository.deleteById(id);
    }

    private HealthInformationResponse mapToResponse(HealthInformation entity) {
        return HealthInformationResponse.builder()
                .healthId(entity.getHealthId())
                .beneficiaryId(entity.getBeneficiaryId())
                .bloodGroup(entity.getBloodGroup())
                .heightCm(entity.getHeightCm())
                .weightKg(entity.getWeightKg())
                .hasDisability(entity.getHasDisability())
                .disabilityType(entity.getDisabilityType())
                .chronicIllness(entity.getChronicIllness())
                .currentMedications(entity.getCurrentMedications())
                .doctorName(entity.getDoctorName())
                .lastCheckupDate(entity.getLastCheckupDate())
                .healthStatus(entity.getHealthStatus())
                .remarks(entity.getRemarks())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
