package com.ngo.donation.mapper;

import org.springframework.stereotype.Component;

import com.ngo.donation.dto.response.DonationReceiptResponse;
import com.ngo.donation.entity.DonationReceipt;

@Component
public class DonationReceiptMapper {

    public DonationReceiptResponse toResponse(DonationReceipt entity) {

        if (entity == null) {
            return null;
        }

        return DonationReceiptResponse.builder()
                .id(entity.getId())
                .receiptNumber(entity.getReceiptNumber())
                .issueDate(entity.getIssueDate())
                .filePath(entity.getFilePath())
                .emailedAt(entity.getEmailedAt())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
