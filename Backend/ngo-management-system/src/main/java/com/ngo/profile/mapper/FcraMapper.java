package com.ngo.profile.mapper;

import org.springframework.stereotype.Component;

import com.ngo.profile.dto.request.CreateFcraRequest;
import com.ngo.profile.dto.request.UpdateFcraRequest;
import com.ngo.profile.dto.response.FcraResponse;
import com.ngo.profile.entity.NgoFcra;

@Component
public class FcraMapper {

    public NgoFcra toEntity(CreateFcraRequest request) {

        if (request == null) {
            return null;
        }

        return NgoFcra.builder()
                .hasFcra(request.getHasFcra())
                .fcraNumber(request.getFcraNumber())
                .registrationDate(request.getRegistrationDate())
                .expiryDate(request.getExpiryDate())
                .designatedBank(request.getDesignatedBank())
                .branchName(request.getBranchName())
                .accountNumber(request.getAccountNumber())
                .swiftCode(request.getSwiftCode())
                .certificate(request.getCertificate())
                .build();
    }

    public void updateEntity(UpdateFcraRequest request, NgoFcra entity) {

        if (request == null || entity == null) {
            return;
        }

        entity.setHasFcra(request.getHasFcra());
        entity.setFcraNumber(request.getFcraNumber());
        entity.setRegistrationDate(request.getRegistrationDate());
        entity.setExpiryDate(request.getExpiryDate());
        entity.setDesignatedBank(request.getDesignatedBank());
        entity.setBranchName(request.getBranchName());
        entity.setAccountNumber(request.getAccountNumber());
        entity.setSwiftCode(request.getSwiftCode());
        entity.setCertificate(request.getCertificate());
    }

    public FcraResponse toResponse(NgoFcra entity) {

        if (entity == null) {
            return null;
        }

        return FcraResponse.builder()
                .id(entity.getId())
                .hasFcra(entity.isHasFcra())
                .fcraNumber(entity.getFcraNumber())
                .registrationDate(entity.getRegistrationDate())
                .expiryDate(entity.getExpiryDate())
                .designatedBank(entity.getDesignatedBank())
                .branchName(entity.getBranchName())
                .accountNumber(entity.getAccountNumber())
                .swiftCode(entity.getSwiftCode())
                .certificate(entity.getCertificate())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}