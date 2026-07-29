package com.ngo.fundraising.service;

import com.ngo.fundraising.dto.request.CreateSocialSharingRequest;
import com.ngo.fundraising.dto.request.UpdateSocialSharingRequest;
import com.ngo.fundraising.dto.response.SocialShareStatisticsResponse;
import com.ngo.fundraising.dto.response.SocialSharingResponse;

public interface SocialSharingService {

    SocialSharingResponse createSocialSharing(Long campaignId, CreateSocialSharingRequest request);

    SocialSharingResponse updateSocialSharing(Long campaignId, UpdateSocialSharingRequest request);

    SocialSharingResponse getSocialSharing(Long campaignId);

    void deleteSocialSharing(Long campaignId);

    SocialSharingResponse recordShare(Long campaignId);

    SocialShareStatisticsResponse getSocialShareStatistics(Long campaignId);
}
