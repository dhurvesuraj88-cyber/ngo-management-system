package com.ngo.donation.mapper;

import org.springframework.stereotype.Component;

import com.ngo.donation.dto.response.DonationCertificateResponse;
import com.ngo.donation.entity.DonationCertificate;

@Component
public class DonationCertificateMapper {

    public DonationCertificateResponse toResponse(DonationCertificate entity) {

        if (entity == null) {
            return null;
        }

        return DonationCertificateResponse.builder()
                .id(entity.getId())
                .certificateNumber(entity.getCertificateNumber())
                .issueDate(entity.getIssueDate())
                .filePath(entity.getFilePath())
                .emailedAt(entity.getEmailedAt())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
