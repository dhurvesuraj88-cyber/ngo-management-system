package com.ngo.fundraising.mapper;

import com.ngo.fundraising.dto.request.CreateSocialSharingRequest;
import com.ngo.fundraising.dto.request.UpdateSocialSharingRequest;
import com.ngo.fundraising.dto.response.SocialSharingResponse;
import com.ngo.fundraising.entity.SocialSharing;
import org.springframework.stereotype.Component;

@Component
public class SocialSharingMapper {

    public SocialSharing toEntity(CreateSocialSharingRequest request) {

        if (request == null) {
            return null;
        }

        return SocialSharing.builder()
                .facebookUrl(request.getFacebookUrl())
                .instagramUrl(request.getInstagramUrl())
                .linkedinUrl(request.getLinkedinUrl())
                .twitterUrl(request.getTwitterUrl())
                .whatsappShareUrl(request.getWhatsappShareUrl())
                .shareCount(0L)
                .build();
    }

    public void updateEntity(UpdateSocialSharingRequest request, SocialSharing entity) {

        if (request == null || entity == null) {
            return;
        }

        if (request.getFacebookUrl() != null) {
            entity.setFacebookUrl(request.getFacebookUrl());
        }
        if (request.getInstagramUrl() != null) {
            entity.setInstagramUrl(request.getInstagramUrl());
        }
        if (request.getLinkedinUrl() != null) {
            entity.setLinkedinUrl(request.getLinkedinUrl());
        }
        if (request.getTwitterUrl() != null) {
            entity.setTwitterUrl(request.getTwitterUrl());
        }
        if (request.getWhatsappShareUrl() != null) {
            entity.setWhatsappShareUrl(request.getWhatsappShareUrl());
        }
    }

    public SocialSharingResponse toResponse(SocialSharing entity) {

        if (entity == null) {
            return null;
        }

        return SocialSharingResponse.builder()
                .id(entity.getId())
                .campaignId(entity.getCampaign() != null ? entity.getCampaign().getId() : null)
                .facebookUrl(entity.getFacebookUrl())
                .instagramUrl(entity.getInstagramUrl())
                .linkedinUrl(entity.getLinkedinUrl())
                .twitterUrl(entity.getTwitterUrl())
                .whatsappShareUrl(entity.getWhatsappShareUrl())
                .shareCount(entity.getShareCount())
                .lastSharedDate(entity.getLastSharedDate())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
