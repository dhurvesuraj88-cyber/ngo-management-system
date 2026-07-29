package com.ngo.fundraising.mapper;

import com.ngo.fundraising.dto.request.CreateCampaignRequest;
import com.ngo.fundraising.dto.request.UpdateCampaignRequest;
import com.ngo.fundraising.dto.response.CampaignResponse;
import com.ngo.fundraising.entity.Campaign;
import com.ngo.fundraising.entity.enums.CampaignStatus;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class CampaignMapper {

    public Campaign toEntity(CreateCampaignRequest request) {

        if (request == null) {
            return null;
        }

        return Campaign.builder()
                .campaignCode(request.getCampaignCode())
                .campaignName(request.getCampaignName())
                .campaignDescription(request.getCampaignDescription())
                .campaignCategory(request.getCampaignCategory())
                .campaignType(request.getCampaignType())
                .organizerName(request.getOrganizerName())
                .organizerEmail(request.getOrganizerEmail())
                .organizerPhone(request.getOrganizerPhone())
                .targetAmount(request.getTargetAmount())
                .currentAmount(BigDecimal.ZERO)
                .currency(request.getCurrency() != null ? request.getCurrency() : "INR")
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .campaignStatus(request.getCampaignStatus() != null ? request.getCampaignStatus() : CampaignStatus.DRAFT)
                .bannerImageUrl(request.getBannerImageUrl())
                .qrCodeImageUrl(request.getQrCodeImageUrl())
                .socialShareUrl(request.getSocialShareUrl())
                .remarks(request.getRemarks())
                .build();
    }

    public void updateEntity(UpdateCampaignRequest request, Campaign entity) {

        if (request == null || entity == null) {
            return;
        }

        if (request.getCampaignCode() != null) {
            entity.setCampaignCode(request.getCampaignCode());
        }
        if (request.getCampaignName() != null) {
            entity.setCampaignName(request.getCampaignName());
        }
        if (request.getCampaignDescription() != null) {
            entity.setCampaignDescription(request.getCampaignDescription());
        }
        if (request.getCampaignCategory() != null) {
            entity.setCampaignCategory(request.getCampaignCategory());
        }
        if (request.getCampaignType() != null) {
            entity.setCampaignType(request.getCampaignType());
        }
        if (request.getOrganizerName() != null) {
            entity.setOrganizerName(request.getOrganizerName());
        }
        if (request.getOrganizerEmail() != null) {
            entity.setOrganizerEmail(request.getOrganizerEmail());
        }
        if (request.getOrganizerPhone() != null) {
            entity.setOrganizerPhone(request.getOrganizerPhone());
        }
        if (request.getTargetAmount() != null) {
            entity.setTargetAmount(request.getTargetAmount());
        }
        if (request.getCurrency() != null) {
            entity.setCurrency(request.getCurrency());
        }
        if (request.getStartDate() != null) {
            entity.setStartDate(request.getStartDate());
        }
        if (request.getEndDate() != null) {
            entity.setEndDate(request.getEndDate());
        }
        if (request.getCampaignStatus() != null) {
            entity.setCampaignStatus(request.getCampaignStatus());
        }
        if (request.getBannerImageUrl() != null) {
            entity.setBannerImageUrl(request.getBannerImageUrl());
        }
        if (request.getQrCodeImageUrl() != null) {
            entity.setQrCodeImageUrl(request.getQrCodeImageUrl());
        }
        if (request.getSocialShareUrl() != null) {
            entity.setSocialShareUrl(request.getSocialShareUrl());
        }
        if (request.getRemarks() != null) {
            entity.setRemarks(request.getRemarks());
        }
    }

    public CampaignResponse toResponse(Campaign entity) {

        if (entity == null) {
            return null;
        }

        return CampaignResponse.builder()
                .id(entity.getId())
                .campaignCode(entity.getCampaignCode())
                .campaignName(entity.getCampaignName())
                .campaignDescription(entity.getCampaignDescription())
                .campaignCategory(entity.getCampaignCategory())
                .campaignType(entity.getCampaignType())
                .organizerName(entity.getOrganizerName())
                .organizerEmail(entity.getOrganizerEmail())
                .organizerPhone(entity.getOrganizerPhone())
                .targetAmount(entity.getTargetAmount())
                .currentAmount(entity.getCurrentAmount())
                .currency(entity.getCurrency())
                .startDate(entity.getStartDate())
                .endDate(entity.getEndDate())
                .campaignStatus(entity.getCampaignStatus())
                .bannerImageUrl(entity.getBannerImageUrl())
                .qrCodeImageUrl(entity.getQrCodeImageUrl())
                .socialShareUrl(entity.getSocialShareUrl())
                .remarks(entity.getRemarks())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
