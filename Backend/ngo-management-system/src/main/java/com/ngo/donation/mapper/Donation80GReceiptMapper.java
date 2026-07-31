package com.ngo.donation.mapper;

import org.springframework.stereotype.Component;

import com.ngo.donation.dto.response.Donation80GReceiptResponse;
import com.ngo.donation.entity.Donation80GReceipt;

@Component
public class Donation80GReceiptMapper {

    public Donation80GReceiptResponse toResponse(Donation80GReceipt entity) {

        if (entity == null) {
            return null;
        }

        return Donation80GReceiptResponse.builder()
                .id(entity.getId())
                .receiptNumber(entity.getReceiptNumber())
                .donorPan(entity.getDonorPan())
                .organizationPan(entity.getOrganizationPan())
                .registration80GNumber(entity.getRegistration80GNumber())
                .issueDate(entity.getIssueDate())
                .filePath(entity.getFilePath())
                .emailedAt(entity.getEmailedAt())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
