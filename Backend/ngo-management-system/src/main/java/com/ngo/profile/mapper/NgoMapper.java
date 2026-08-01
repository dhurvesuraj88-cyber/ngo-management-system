package com.ngo.profile.mapper;

import org.springframework.stereotype.Component;

import com.ngo.profile.dto.request.CreateNgoRequest;
import com.ngo.profile.dto.request.UpdateNgoRequest;
import com.ngo.profile.dto.response.NgoResponse;
import com.ngo.profile.entity.Ngo;

@Component
public class NgoMapper {

    public Ngo toEntity(CreateNgoRequest request) {

        if (request == null) {
            return null;
        }

        return Ngo.builder()
                .ngoName(request.getNgoName())
                .shortName(request.getShortName())
                .ngoCode(request.getNgoCode())
                .ngoType(request.getNgoType())
                .establishedDate(request.getEstablishedDate())
                .mission(request.getMission())
                .vision(request.getVision())
                .about(request.getAbout())
                .website(request.getWebsite())
                .email(request.getEmail())
                .mobile(request.getMobile())
                .alternateMobile(request.getAlternateMobile())
                .logo(request.getLogo())
                .address(request.getAddress())
                .state(request.getState())
                .district(request.getDistrict())
                .city(request.getCity())
                .pincode(request.getPincode())
                .build();
    }

    public void updateEntity(UpdateNgoRequest request, Ngo ngo) {

        if (request == null || ngo == null) {
            return;
        }

        ngo.setNgoName(request.getNgoName());
        ngo.setShortName(request.getShortName());
        ngo.setNgoCode(request.getNgoCode());
        ngo.setNgoType(request.getNgoType());
        ngo.setEstablishedDate(request.getEstablishedDate());
        ngo.setMission(request.getMission());
        ngo.setVision(request.getVision());
        ngo.setAbout(request.getAbout());
        ngo.setWebsite(request.getWebsite());
        ngo.setEmail(request.getEmail());
        ngo.setMobile(request.getMobile());
        ngo.setAlternateMobile(request.getAlternateMobile());
        ngo.setLogo(request.getLogo());
        ngo.setAddress(request.getAddress());
        ngo.setState(request.getState());
        ngo.setDistrict(request.getDistrict());
        ngo.setCity(request.getCity());
        ngo.setPincode(request.getPincode());

        if (request.getStatus() != null) {
            ngo.setStatus(request.getStatus());
        }
    }

    public NgoResponse toResponse(Ngo ngo) {

        if (ngo == null) {
            return null;
        }

        return NgoResponse.builder()
                .id(ngo.getId())
                .ngoName(ngo.getNgoName())
                .shortName(ngo.getShortName())
                .ngoCode(ngo.getNgoCode())
                .ngoType(ngo.getNgoType())
                .establishedDate(ngo.getEstablishedDate())
                .mission(ngo.getMission())
                .vision(ngo.getVision())
                .about(ngo.getAbout())
                .website(ngo.getWebsite())
                .email(ngo.getEmail())
                .mobile(ngo.getMobile())
                .alternateMobile(ngo.getAlternateMobile())
                .logo(ngo.getLogo())
                .address(ngo.getAddress())
                .state(ngo.getState())
                .district(ngo.getDistrict())
                .city(ngo.getCity())
                .pincode(ngo.getPincode())
                .status(ngo.getStatus())
                .createdAt(ngo.getCreatedAt())
                .updatedAt(ngo.getUpdatedAt())
                .build();
    }
}