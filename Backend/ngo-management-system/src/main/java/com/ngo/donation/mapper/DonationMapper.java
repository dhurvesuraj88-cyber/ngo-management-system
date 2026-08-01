package com.ngo.donation.mapper;

import org.springframework.stereotype.Component;

import com.ngo.donation.dto.request.CreateDonationRequest;
import com.ngo.donation.dto.request.UpdateDonationRequest;
import com.ngo.donation.dto.response.DonationResponse;
import com.ngo.donation.entity.Donation;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DonationMapper {

    private final OnlinePaymentMapper onlinePaymentMapper;
    private final OfflineCollectionMapper offlineCollectionMapper;

    /**
     * Maps only the core donation fields. {@code donationNumber}, the
     * owning {@code ngo}, {@code status}, and the {@code onlinePayment}/
     * {@code offlineCollection} children are all assembled separately by
     * {@code DonationServiceImpl}, since they depend on more than just
     * this request (generated values, the resolved {@code Ngo}, the
     * resolved {@code NgoBranch}).
     */
    public Donation toEntity(CreateDonationRequest request) {

        if (request == null) {
            return null;
        }


        return Donation.builder()
                .donationDate(request.getDonationDate())
                .donorName(request.getDonorName())
                .donorType(request.getDonorType())
                .email(request.getEmail())
                .phone(request.getPhone())
                .address(request.getAddress())
                .city(request.getCity())
                .state(request.getState())
                .country(request.getCountry() != null ? request.getCountry() : "India")
                .pincode(request.getPincode())
                .panNumber(request.getPanNumber())
                .aadhaarNumber(request.getAadhaarNumber())
                .amount(request.getAmount())
                .currency(request.getCurrency() != null ? request.getCurrency() : "INR")
                .purpose(request.getPurpose())
                .project(request.getProject())
                .category(request.getCategory())
                .customCategoryName(request.getCustomCategoryName())
                .donationType(request.getDonationType())
                .mode(request.getMode())
                .anonymous(request.isAnonymous())
                .notes(request.getNotes())
                .build();
    }

    public void updateEntity(UpdateDonationRequest request, Donation entity) {

        if (request == null || entity == null) {
            return;
        }

        entity.setDonationDate(request.getDonationDate());
        entity.setDonorName(request.getDonorName());
        entity.setDonorType(request.getDonorType());
        entity.setEmail(request.getEmail());
        entity.setPhone(request.getPhone());
        entity.setAddress(request.getAddress());
        entity.setCity(request.getCity());
        entity.setState(request.getState());
        entity.setCountry(request.getCountry());
        entity.setPincode(request.getPincode());
        entity.setPanNumber(request.getPanNumber());
        entity.setAadhaarNumber(request.getAadhaarNumber());
        entity.setAmount(request.getAmount());
        entity.setCurrency(request.getCurrency());
        entity.setPurpose(request.getPurpose());
        entity.setProject(request.getProject());
        entity.setCategory(request.getCategory());
        entity.setCustomCategoryName(request.getCustomCategoryName());
        entity.setDonationType(request.getDonationType());
        entity.setMode(request.getMode());
        entity.setAnonymous(request.isAnonymous());
        entity.setNotes(request.getNotes());

        if (request.getStatus() != null) {
            entity.setStatus(request.getStatus());
        }
    }

    public DonationResponse toResponse(Donation entity) {

        if (entity == null) {
            return null;
        }

        return DonationResponse.builder()
                .id(entity.getId())
                .donationNumber(entity.getDonationNumber())
                .donationDate(entity.getDonationDate())
                .donorName(entity.getDonorName())
                .donorType(entity.getDonorType())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .address(entity.getAddress())
                .city(entity.getCity())
                .state(entity.getState())
                .country(entity.getCountry())
                .pincode(entity.getPincode())
                .panNumber(entity.getPanNumber())
                .aadhaarNumber(entity.getAadhaarNumber())
                .amount(entity.getAmount())
                .currency(entity.getCurrency())
                .purpose(entity.getPurpose())
                .campaignId(
                	    entity.getCampaign() != null
                	        ? entity.getCampaign().getId()
                	        : null
                	)
                .campaignName(
                	    entity.getCampaign() != null
                	        ? entity.getCampaign().getCampaignName()
                	        : null
                	)
                .project(entity.getProject())
                .category(entity.getCategory())
                .customCategoryName(entity.getCustomCategoryName())
                .donationType(entity.getDonationType())
                .mode(entity.getMode())
                .status(entity.getStatus())
                .anonymous(entity.isAnonymous())
                .notes(entity.getNotes())
                .recurringScheduleId(entity.getRecurringSchedule() != null ? entity.getRecurringSchedule().getId() : null)
                .onlinePayment(onlinePaymentMapper.toResponse(entity.getOnlinePayment()))
                .offlineCollection(offlineCollectionMapper.toResponse(entity.getOfflineCollection()))
                .receiptGenerated(entity.getReceipt() != null)
                .taxExemptionReceiptGenerated(entity.getTaxExemptionReceipt() != null)
                .certificateGenerated(entity.getCertificate() != null)
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
