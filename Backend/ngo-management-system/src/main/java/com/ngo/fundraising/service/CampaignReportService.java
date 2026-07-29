package com.ngo.fundraising.service;

import com.ngo.fundraising.dto.response.CampaignProgressResponse;
import com.ngo.fundraising.dto.response.DonationSummaryResponse;
import com.ngo.fundraising.dto.response.GoalAchievementResponse;
import com.ngo.fundraising.dto.response.MonthlyDonationResponse;
import com.ngo.fundraising.dto.response.ReportSummaryResponse;
import com.ngo.fundraising.dto.response.TopCampaignResponse;

import java.util.List;

public interface CampaignReportService {

    ReportSummaryResponse getSummary();

    List<TopCampaignResponse> getTopCampaigns();

    List<MonthlyDonationResponse> getMonthlyDonations();

    List<CampaignProgressResponse> getCampaignProgress();

    DonationSummaryResponse getDonationSummary();

    List<GoalAchievementResponse> getGoalAchievement();
}
