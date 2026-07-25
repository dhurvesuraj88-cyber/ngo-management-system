package com.ngo.profile.mapper;

import org.springframework.stereotype.Component;

import com.ngo.profile.dto.request.CreateTaxDetailsRequest;
import com.ngo.profile.dto.request.UpdateTaxDetailsRequest;
import com.ngo.profile.dto.response.TaxDetailsResponse;
import com.ngo.profile.entity.NgoTaxDetails;

@Component
public class TaxDetailsMapper {

    public NgoTaxDetails toEntity(CreateTaxDetailsRequest request) {

        if (request == null) {
            return null;
        }

        return NgoTaxDetails.builder()
                .panNumber(request.getPanNumber())
                .panHolderName(request.getPanHolderName())
                .panFile(request.getPanFile())
                .gstAvailable(request.getGstAvailable())
                .gstNumber(request.getGstNumber())
                .gstRegistrationDate(request.getGstRegistrationDate())
                .gstCertificate(request.getGstCertificate())
                .build();
    }

    public void updateEntity(UpdateTaxDetailsRequest request,
                             NgoTaxDetails entity) {

        if (request == null || entity == null) {
            return;
        }

        entity.setPanNumber(request.getPanNumber());
        entity.setPanHolderName(request.getPanHolderName());
        entity.setPanFile(request.getPanFile());
        entity.setGstAvailable(request.getGstAvailable());
        entity.setGstNumber(request.getGstNumber());
        entity.setGstRegistrationDate(request.getGstRegistrationDate());
        entity.setGstCertificate(request.getGstCertificate());
    }

    public TaxDetailsResponse toResponse(NgoTaxDetails entity) {

        if (entity == null) {
            return null;
        }

        return TaxDetailsResponse.builder()
                .id(entity.getId())
                .panNumber(entity.getPanNumber())
                .panHolderName(entity.getPanHolderName())
                .panFile(entity.getPanFile())
                .gstAvailable(entity.isGstAvailable())
                .gstNumber(entity.getGstNumber())
                .gstRegistrationDate(entity.getGstRegistrationDate())
                .gstCertificate(entity.getGstCertificate())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}