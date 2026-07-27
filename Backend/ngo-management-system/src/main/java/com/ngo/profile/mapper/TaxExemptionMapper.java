package com.ngo.profile.mapper;

import org.springframework.stereotype.Component;

import com.ngo.profile.dto.request.CreateTaxExemptionRequest;
import com.ngo.profile.dto.request.UpdateTaxExemptionRequest;
import com.ngo.profile.dto.response.TaxExemptionResponse;
import com.ngo.profile.entity.NgoTaxExemption;

@Component
public class TaxExemptionMapper {

    public NgoTaxExemption toEntity(CreateTaxExemptionRequest request) {

        if (request == null) {
            return null;
        }

        return NgoTaxExemption.builder()
                .registration12A(request.getRegistration12A())
                .registrationDate12A(request.getRegistrationDate12A())
                .expiryDate12A(request.getExpiryDate12A())
                .certificate12A(request.getCertificate12A())
                .registration80G(request.getRegistration80G())
                .registrationDate80G(request.getRegistrationDate80G())
                .expiryDate80G(request.getExpiryDate80G())
                .certificate80G(request.getCertificate80G())
                .build();
    }

    public void updateEntity(UpdateTaxExemptionRequest request,
                             NgoTaxExemption entity) {

        if (request == null || entity == null) {
            return;
        }

        entity.setRegistration12A(request.getRegistration12A());
        entity.setRegistrationDate12A(request.getRegistrationDate12A());
        entity.setExpiryDate12A(request.getExpiryDate12A());
        entity.setCertificate12A(request.getCertificate12A());
        entity.setRegistration80G(request.getRegistration80G());
        entity.setRegistrationDate80G(request.getRegistrationDate80G());
        entity.setExpiryDate80G(request.getExpiryDate80G());
        entity.setCertificate80G(request.getCertificate80G());
    }

    public TaxExemptionResponse toResponse(NgoTaxExemption entity) {

        if (entity == null) {
            return null;
        }

        return TaxExemptionResponse.builder()
                .id(entity.getId())
                .registration12A(entity.getRegistration12A())
                .registrationDate12A(entity.getRegistrationDate12A())
                .expiryDate12A(entity.getExpiryDate12A())
                .certificate12A(entity.getCertificate12A())
                .registration80G(entity.getRegistration80G())
                .registrationDate80G(entity.getRegistrationDate80G())
                .expiryDate80G(entity.getExpiryDate80G())
                .certificate80G(entity.getCertificate80G())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}