package com.ngo.fundraising.service;

import com.ngo.fundraising.common.PageResponse;
import com.ngo.fundraising.dto.request.CreateCampaignRequest;
import com.ngo.fundraising.dto.request.UpdateCampaignRequest;
import com.ngo.fundraising.dto.request.UpdateGoalRequest;
import com.ngo.fundraising.dto.response.CampaignResponse;
import com.ngo.fundraising.dto.response.CampaignStatisticsResponse;
import com.ngo.fundraising.dto.response.GoalProgressResponse;
import com.ngo.fundraising.entity.enums.CampaignStatus;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface CampaignService {

    CampaignResponse createCampaign(CreateCampaignRequest request);

    CampaignResponse updateCampaign(Long campaignId, UpdateCampaignRequest request);

    CampaignResponse getCampaign(Long campaignId);

    void deleteCampaign(Long campaignId);

    /**
     * Unified search/filter/pagination/sorting entry point for campaigns.
     * Every parameter is optional; omitted filters are simply not applied.
     */
    PageResponse<CampaignResponse> searchCampaigns(String keyword,
                                                     CampaignStatus campaignStatus,
                                                     String campaignCategory,
                                                     LocalDate startDateFrom,
                                                     LocalDate startDateTo,
                                                     Pageable pageable);

    GoalProgressResponse getGoalProgress(Long campaignId);

    GoalProgressResponse updateGoal(Long campaignId, UpdateGoalRequest request);

    CampaignStatisticsResponse getCampaignStatistics(Long campaignId);
}
