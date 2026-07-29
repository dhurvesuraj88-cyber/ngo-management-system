package com.ngo.fundraising.controller;

import com.ngo.fundraising.dto.response.CampaignProgressResponse;
import com.ngo.fundraising.dto.response.DonationSummaryResponse;
import com.ngo.fundraising.dto.response.GoalAchievementResponse;
import com.ngo.fundraising.dto.response.MonthlyDonationResponse;
import com.ngo.fundraising.dto.response.ReportSummaryResponse;
import com.ngo.fundraising.dto.response.TopCampaignResponse;
import com.ngo.fundraising.service.CampaignReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST API for organization-wide fundraising reports.
 */
@RestController
@RequestMapping("/api/fundraising/reports")
@RequiredArgsConstructor
@Validated
public class CampaignReportController {

    private final CampaignReportService reportService;

    @GetMapping("/summary")
    public ResponseEntity<ReportSummaryResponse> getSummary() {

        return ResponseEntity.ok(
                reportService.getSummary());
    }

    @GetMapping("/top-campaigns")
    public ResponseEntity<List<TopCampaignResponse>> getTopCampaigns() {

        return ResponseEntity.ok(
                reportService.getTopCampaigns());
    }

    @GetMapping("/monthly-donations")
    public ResponseEntity<List<MonthlyDonationResponse>> getMonthlyDonations() {

        return ResponseEntity.ok(
                reportService.getMonthlyDonations());
    }

    @GetMapping("/campaign-progress")
    public ResponseEntity<List<CampaignProgressResponse>> getCampaignProgress() {

        return ResponseEntity.ok(
                reportService.getCampaignProgress());
    }

    @GetMapping("/donation-summary")
    public ResponseEntity<DonationSummaryResponse> getDonationSummary() {

        return ResponseEntity.ok(
                reportService.getDonationSummary());
    }

    @GetMapping("/goal-achievement")
    public ResponseEntity<List<GoalAchievementResponse>> getGoalAchievement() {

        return ResponseEntity.ok(
                reportService.getGoalAchievement());
    }
}
