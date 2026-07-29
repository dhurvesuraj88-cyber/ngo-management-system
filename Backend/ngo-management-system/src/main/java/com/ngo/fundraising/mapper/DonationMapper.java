package com.ngo.fundraising.mapper;

import com.ngo.fundraising.dto.request.CreateDonationRequest;
import com.ngo.fundraising.dto.request.UpdateDonationRequest;
import com.ngo.fundraising.dto.response.DonationResponse;
import com.ngo.fundraising.entity.Donation;
import com.ngo.fundraising.entity.enums.PaymentStatus;
import org.springframework.stereotype.Component;

@Component
public class DonationMapper {

    public Donation toEntity(CreateDonationRequest request) {

        if (request == null) {
            return null;
        }

        return Donation.builder()
                .donorName(request.getDonorName())
                .donorEmail(request.getDonorEmail())
                .donorPhone(request.getDonorPhone())
                .amount(request.getAmount())
                .currency(request.getCurrency() != null ? request.getCurrency() : "INR")
                .donationDate(request.getDonationDate())
                .paymentMethod(request.getPaymentMethod())
                .paymentStatus(request.getPaymentStatus() != null ? request.getPaymentStatus() : PaymentStatus.PENDING)
                .transactionId(request.getTransactionId())
                .anonymousDonation(request.isAnonymousDonation())
                .remarks(request.getRemarks())
                .build();
    }

    public void updateEntity(UpdateDonationRequest request, Donation entity) {

        if (request == null || entity == null) {
            return;
        }

        if (request.getDonorName() != null) {
            entity.setDonorName(request.getDonorName());
        }
        if (request.getDonorEmail() != null) {
            entity.setDonorEmail(request.getDonorEmail());
        }
        if (request.getDonorPhone() != null) {
            entity.setDonorPhone(request.getDonorPhone());
        }
        if (request.getAmount() != null) {
            entity.setAmount(request.getAmount());
        }
        if (request.getCurrency() != null) {
            entity.setCurrency(request.getCurrency());
        }
        if (request.getDonationDate() != null) {
            entity.setDonationDate(request.getDonationDate());
        }
        if (request.getPaymentMethod() != null) {
            entity.setPaymentMethod(request.getPaymentMethod());
        }
        if (request.getPaymentStatus() != null) {
            entity.setPaymentStatus(request.getPaymentStatus());
        }
        if (request.getTransactionId() != null) {
            entity.setTransactionId(request.getTransactionId());
        }
        if (request.getAnonymousDonation() != null) {
            entity.setAnonymousDonation(request.getAnonymousDonation());
        }
        if (request.getRemarks() != null) {
            entity.setRemarks(request.getRemarks());
        }
    }

    public DonationResponse toResponse(Donation entity) {

        if (entity == null) {
            return null;
        }

        return DonationResponse.builder()
                .id(entity.getId())
                .campaignId(entity.getCampaign() != null ? entity.getCampaign().getId() : null)
                .donorName(entity.getDonorName())
                .donorEmail(entity.getDonorEmail())
                .donorPhone(entity.getDonorPhone())
                .amount(entity.getAmount())
                .currency(entity.getCurrency())
                .donationDate(entity.getDonationDate())
                .paymentMethod(entity.getPaymentMethod())
                .paymentStatus(entity.getPaymentStatus())
                .transactionId(entity.getTransactionId())
                .anonymousDonation(entity.isAnonymousDonation())
                .remarks(entity.getRemarks())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
