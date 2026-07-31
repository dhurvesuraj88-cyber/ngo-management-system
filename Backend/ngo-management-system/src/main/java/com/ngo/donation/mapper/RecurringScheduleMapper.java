package com.ngo.donation.mapper;


import org.springframework.stereotype.Component;

import com.ngo.donation.dto.request.CreateRecurringScheduleRequest;
import com.ngo.donation.dto.request.UpdateRecurringScheduleRequest;
import com.ngo.donation.dto.response.RecurringScheduleResponse;
import com.ngo.donation.entity.DonationRecurringSchedule;

@Component
public class RecurringScheduleMapper {

    public DonationRecurringSchedule toEntity(CreateRecurringScheduleRequest request) {

        if (request == null) {
            return null;
        }

        return DonationRecurringSchedule.builder()
                .donorName(request.getDonorName())
                .donorType(request.getDonorType())
                .email(request.getEmail())
                .phone(request.getPhone())
                .panNumber(request.getPanNumber())
                .amount(request.getAmount())
                .currency(request.getCurrency() != null ? request.getCurrency() : "INR")
                .purpose(request.getPurpose())
                .category(request.getCategory())
                .customCategoryName(request.getCustomCategoryName())
                .mode(request.getMode())
                .frequency(request.getFrequency())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .build();
    }

    public void updateEntity(UpdateRecurringScheduleRequest request, DonationRecurringSchedule entity) {

        if (request == null || entity == null) {
            return;
        }

        entity.setDonorName(request.getDonorName());
        entity.setDonorType(request.getDonorType());
        entity.setEmail(request.getEmail());
        entity.setPhone(request.getPhone());
        entity.setPanNumber(request.getPanNumber());
        entity.setAmount(request.getAmount());
        entity.setCurrency(request.getCurrency());
        entity.setPurpose(request.getPurpose());
        entity.setCategory(request.getCategory());
        entity.setCustomCategoryName(request.getCustomCategoryName());
        entity.setMode(request.getMode());
        entity.setFrequency(request.getFrequency());
        entity.setEndDate(request.getEndDate());

        if (request.getStatus() != null) {
            entity.setStatus(request.getStatus());
        }
    }

    public RecurringScheduleResponse toResponse(DonationRecurringSchedule entity) {

        if (entity == null) {
            return null;
        }

        return RecurringScheduleResponse.builder()
                .id(entity.getId())
                .donorName(entity.getDonorName())
                .donorType(entity.getDonorType())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .panNumber(entity.getPanNumber())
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
                .category(entity.getCategory())
                .customCategoryName(entity.getCustomCategoryName())
                .mode(entity.getMode())
                .frequency(entity.getFrequency())
                .startDate(entity.getStartDate())
                .endDate(entity.getEndDate())
                .nextDueDate(entity.getNextDueDate())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
