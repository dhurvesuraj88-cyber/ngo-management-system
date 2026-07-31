package com.ngo.beneficiary.serviceImpl;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.beneficiary.dto.request.BeneficiaryRegistrationRequest;
import com.ngo.beneficiary.dto.response.BeneficiaryRegistrationResponse;
import com.ngo.beneficiary.entity.BeneficiaryRegistration;
import com.ngo.beneficiary.exception.ResourceNotFoundException;
import com.ngo.beneficiary.repository.BeneficiaryRegistrationRepository;
import com.ngo.beneficiary.service.BeneficiaryRegistrationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BeneficiaryRegistrationServiceImpl implements BeneficiaryRegistrationService {

    private final BeneficiaryRegistrationRepository repository;

    @Override
    public BeneficiaryRegistrationResponse createBeneficiaryRegistration(BeneficiaryRegistrationRequest request) {
        BeneficiaryRegistration entity = BeneficiaryRegistration.builder()
                .beneficiaryCode(request.getBeneficiaryCode())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .gender(request.getGender())
                .dateOfBirth(request.getDateOfBirth())
                .contactNumber(request.getContactNumber())
                .alternateNumber(request.getAlternateNumber())
                .email(request.getEmail())
                .address(request.getAddress())
                .city(request.getCity())
                .state(request.getState())
                .country(request.getCountry())
                .postalCode(request.getPostalCode())
                .category(request.getCategory())
                .registrationDate(request.getRegistrationDate())
                .status(request.getStatus())
                .remarks(request.getRemarks())
                .build();

        BeneficiaryRegistration saved = repository.save(entity);
        return mapToResponse(saved);
    }

    @Override
    public BeneficiaryRegistrationResponse updateBeneficiaryRegistration(Long id, BeneficiaryRegistrationRequest request) {
        BeneficiaryRegistration entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("BeneficiaryRegistration not found with id: " + id));

        entity.setBeneficiaryCode(request.getBeneficiaryCode());
        entity.setFirstName(request.getFirstName());
        entity.setLastName(request.getLastName());
        entity.setGender(request.getGender());
        entity.setDateOfBirth(request.getDateOfBirth());
        entity.setContactNumber(request.getContactNumber());
        entity.setAlternateNumber(request.getAlternateNumber());
        entity.setEmail(request.getEmail());
        entity.setAddress(request.getAddress());
        entity.setCity(request.getCity());
        entity.setState(request.getState());
        entity.setCountry(request.getCountry());
        entity.setPostalCode(request.getPostalCode());
        entity.setCategory(request.getCategory());
        entity.setRegistrationDate(request.getRegistrationDate());
        entity.setStatus(request.getStatus());
        entity.setRemarks(request.getRemarks());

        BeneficiaryRegistration updated = repository.save(entity);
        return mapToResponse(updated);
    }

    @Override
    public BeneficiaryRegistrationResponse getBeneficiaryRegistrationById(Long id) {
        BeneficiaryRegistration entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("BeneficiaryRegistration not found with id: " + id));
        return mapToResponse(entity);
    }

    @Override
    public List<BeneficiaryRegistrationResponse> getAllBeneficiaryRegistrations() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteBeneficiaryRegistration(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("BeneficiaryRegistration not found with id: " + id);
        }
        repository.deleteById(id);
    }

    private BeneficiaryRegistrationResponse mapToResponse(BeneficiaryRegistration entity) {
        return BeneficiaryRegistrationResponse.builder()
                .beneficiaryId(entity.getBeneficiaryId())
                .beneficiaryCode(entity.getBeneficiaryCode())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .gender(entity.getGender())
                .dateOfBirth(entity.getDateOfBirth())
                .contactNumber(entity.getContactNumber())
                .alternateNumber(entity.getAlternateNumber())
                .email(entity.getEmail())
                .address(entity.getAddress())
                .city(entity.getCity())
                .state(entity.getState())
                .country(entity.getCountry())
                .postalCode(entity.getPostalCode())
                .category(entity.getCategory())
                .registrationDate(entity.getRegistrationDate())
                .status(entity.getStatus())
                .remarks(entity.getRemarks())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
