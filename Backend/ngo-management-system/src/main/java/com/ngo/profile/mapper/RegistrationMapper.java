package com.ngo.profile.mapper;

import org.springframework.stereotype.Component;

import com.ngo.profile.dto.request.CreateRegistrationRequest;
import com.ngo.profile.dto.request.UpdateRegistrationRequest;
import com.ngo.profile.dto.response.RegistrationResponse;
import com.ngo.profile.entity.NgoRegistration;

@Component
public class RegistrationMapper {

    public NgoRegistration toEntity(CreateRegistrationRequest request) {

        if (request == null) {
            return null;
        }

        return NgoRegistration.builder()
                .registrationType(request.getRegistrationType())
                .registrationNumber(request.getRegistrationNumber())
                .registrationDate(request.getRegistrationDate())
                .issuingAuthority(request.getIssuingAuthority())
                .validTill(request.getValidTill())
                .certificatePath(request.getCertificatePath())
                .build();
    }

    public void updateEntity(UpdateRegistrationRequest request,
                             NgoRegistration entity) {

        if (request == null || entity == null) {
            return;
        }

        entity.setRegistrationType(request.getRegistrationType());
        entity.setRegistrationNumber(request.getRegistrationNumber());
        entity.setRegistrationDate(request.getRegistrationDate());
        entity.setIssuingAuthority(request.getIssuingAuthority());
        entity.setValidTill(request.getValidTill());
        entity.setCertificatePath(request.getCertificatePath());
    }

    public RegistrationResponse toResponse(NgoRegistration entity) {

        if (entity == null) {
            return null;
        }

        return RegistrationResponse.builder()
                .id(entity.getId())
                .registrationType(entity.getRegistrationType())
                .registrationNumber(entity.getRegistrationNumber())
                .registrationDate(entity.getRegistrationDate())
                .issuingAuthority(entity.getIssuingAuthority())
                .validTill(entity.getValidTill())
                .certificatePath(entity.getCertificatePath())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}