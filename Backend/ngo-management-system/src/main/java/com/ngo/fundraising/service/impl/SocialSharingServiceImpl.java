package com.ngo.fundraising.service.impl;

import com.ngo.fundraising.dto.request.CreateSocialSharingRequest;
import com.ngo.fundraising.dto.request.UpdateSocialSharingRequest;
import com.ngo.fundraising.dto.response.SocialShareStatisticsResponse;
import com.ngo.fundraising.dto.response.SocialSharingResponse;
import com.ngo.fundraising.entity.Campaign;
import com.ngo.fundraising.entity.SocialSharing;
import com.ngo.fundraising.exception.DuplicateResourceException;
import com.ngo.fundraising.exception.ResourceNotFoundException;
import com.ngo.fundraising.mapper.SocialSharingMapper;
import com.ngo.fundraising.repository.CampaignRepository;
import com.ngo.fundraising.repository.SocialSharingRepository;
import com.ngo.fundraising.service.SocialSharingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
@RequiredArgsConstructor
public class SocialSharingServiceImpl implements SocialSharingService {

    private final CampaignRepository campaignRepository;
    private final SocialSharingRepository socialSharingRepository;
    private final SocialSharingMapper socialSharingMapper;

    // ============================================================
    // PRIVATE HELPERS
    // ============================================================

    private Campaign getCampaignEntity(Long campaignId) {

        return campaignRepository.findByIdAndDeletedFalse(campaignId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Campaign", campaignId));
    }

    private SocialSharing getSocialSharingEntity(Long campaignId) {

        return socialSharingRepository.findByCampaignIdAndDeletedFalse(campaignId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("SocialSharing", campaignId));
    }

    // ============================================================
    // SOCIAL SHARING CRUD
    // ============================================================

    @Override
    public SocialSharingResponse createSocialSharing(Long campaignId, CreateSocialSharingRequest request) {

        Campaign campaign = getCampaignEntity(campaignId);

        if (socialSharingRepository.existsByCampaignIdAndDeletedFalse(campaignId)) {
            throw DuplicateResourceException.forField("SocialSharing", "campaignId", campaignId);
        }

        SocialSharing socialSharing = socialSharingMapper.toEntity(request);
        socialSharing.setCampaign(campaign);

        socialSharing = socialSharingRepository.save(socialSharing);

        return socialSharingMapper.toResponse(socialSharing);
    }

    @Override
    public SocialSharingResponse updateSocialSharing(Long campaignId, UpdateSocialSharingRequest request) {

        getCampaignEntity(campaignId);

        SocialSharing socialSharing = getSocialSharingEntity(campaignId);

        socialSharingMapper.updateEntity(request, socialSharing);

        socialSharing = socialSharingRepository.save(socialSharing);

        return socialSharingMapper.toResponse(socialSharing);
    }

    @Override
    @Transactional(readOnly = true)
    public SocialSharingResponse getSocialSharing(Long campaignId) {

        getCampaignEntity(campaignId);

        return socialSharingMapper.toResponse(getSocialSharingEntity(campaignId));
    }

    @Override
    public void deleteSocialSharing(Long campaignId) {

        getCampaignEntity(campaignId);

        SocialSharing socialSharing = getSocialSharingEntity(campaignId);

        socialSharing.setDeleted(true);

        socialSharingRepository.save(socialSharing);
    }

    @Override
    public SocialSharingResponse recordShare(Long campaignId) {

        getCampaignEntity(campaignId);

        SocialSharing socialSharing = getSocialSharingEntity(campaignId);

        socialSharing.setShareCount(socialSharing.getShareCount() + 1);
        socialSharing.setLastSharedDate(LocalDateTime.now());

        socialSharing = socialSharingRepository.save(socialSharing);

        return socialSharingMapper.toResponse(socialSharing);
    }

    @Override
    @Transactional(readOnly = true)
    public SocialShareStatisticsResponse getSocialShareStatistics(Long campaignId) {

        getCampaignEntity(campaignId);

        SocialSharing socialSharing = getSocialSharingEntity(campaignId);

        int platformsConfigured = 0;
        if (socialSharing.getFacebookUrl() != null && !socialSharing.getFacebookUrl().isBlank()) platformsConfigured++;
        if (socialSharing.getInstagramUrl() != null && !socialSharing.getInstagramUrl().isBlank()) platformsConfigured++;
        if (socialSharing.getLinkedinUrl() != null && !socialSharing.getLinkedinUrl().isBlank()) platformsConfigured++;
        if (socialSharing.getTwitterUrl() != null && !socialSharing.getTwitterUrl().isBlank()) platformsConfigured++;
        if (socialSharing.getWhatsappShareUrl() != null && !socialSharing.getWhatsappShareUrl().isBlank()) platformsConfigured++;

        return SocialShareStatisticsResponse.builder()
                .campaignId(campaignId)
                .shareCount(socialSharing.getShareCount())
                .lastSharedDate(socialSharing.getLastSharedDate())
                .platformsConfigured(platformsConfigured)
                .build();
    }
}
