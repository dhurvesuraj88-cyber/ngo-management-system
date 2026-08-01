package com.ngo.profile.mapper;

import org.springframework.stereotype.Component;

import com.ngo.profile.dto.request.CreateBranchRequest;
import com.ngo.profile.dto.request.UpdateBranchRequest;
import com.ngo.profile.dto.response.BranchResponse;
import com.ngo.profile.entity.NgoBranch;

@Component
public class BranchMapper {

    public NgoBranch toEntity(CreateBranchRequest request) {

        if (request == null) {
            return null;
        }

        return NgoBranch.builder()
                .branchName(request.getBranchName())
                .branchCode(request.getBranchCode())
                .branchType(request.getBranchType())
                .address(request.getAddress())
                .state(request.getState())
                .district(request.getDistrict())
                .city(request.getCity())
                .pincode(request.getPincode())
                .contactPerson(request.getContactPerson())
                .email(request.getEmail())
                .phone(request.getPhone())
                .status(request.getStatus())
                .build();
    }

    public void updateEntity(UpdateBranchRequest request, NgoBranch entity) {

        if (request == null || entity == null) {
            return;
        }

        entity.setBranchName(request.getBranchName());
        entity.setBranchCode(request.getBranchCode());
        entity.setBranchType(request.getBranchType());
        entity.setAddress(request.getAddress());
        entity.setState(request.getState());
        entity.setDistrict(request.getDistrict());
        entity.setCity(request.getCity());
        entity.setPincode(request.getPincode());
        entity.setContactPerson(request.getContactPerson());
        entity.setEmail(request.getEmail());
        entity.setPhone(request.getPhone());
        entity.setStatus(request.getStatus());
    }

    public BranchResponse toResponse(NgoBranch entity) {

        if (entity == null) {
            return null;
        }

        return BranchResponse.builder()
                .id(entity.getId())
                .branchName(entity.getBranchName())
                .branchCode(entity.getBranchCode())
                .branchType(entity.getBranchType())
                .address(entity.getAddress())
                .state(entity.getState())
                .district(entity.getDistrict())
                .city(entity.getCity())
                .pincode(entity.getPincode())
                .contactPerson(entity.getContactPerson())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}