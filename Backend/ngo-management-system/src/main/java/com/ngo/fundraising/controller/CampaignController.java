package com.ngo.fundraising.controller;

import com.ngo.fundraising.common.PageResponse;
import com.ngo.fundraising.dto.request.CreateCampaignRequest;
import com.ngo.fundraising.dto.request.UpdateCampaignRequest;
import com.ngo.fundraising.dto.request.UpdateGoalRequest;
import com.ngo.fundraising.dto.response.CampaignResponse;
import com.ngo.fundraising.dto.response.CampaignStatisticsResponse;
import com.ngo.fundraising.dto.response.GoalProgressResponse;
import com.ngo.fundraising.entity.enums.CampaignStatus;
import com.ngo.fundraising.service.CampaignService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

/**
 * REST API for the {@code Campaign} aggregate root: planning-level CRUD,
 * a unified search/filter/pagination/sorting endpoint, and goal-tracking
 * endpoints.
 */
@RestController
@RequestMapping("/api/fundraising/campaigns")
@RequiredArgsConstructor
@Validated
public class CampaignController {

    private final CampaignService campaignService;

    @PostMapping
    public ResponseEntity<CampaignResponse> createCampaign(
            @Valid @RequestBody CreateCampaignRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(campaignService.createCampaign(request));
    }

    @PutMapping("/{campaignId}")
    public ResponseEntity<CampaignResponse> updateCampaign(
            @PathVariable Long campaignId,
            @Valid @RequestBody UpdateCampaignRequest request) {

        return ResponseEntity.ok(
                campaignService.updateCampaign(campaignId, request));
    }

    @GetMapping("/{campaignId}")
    public ResponseEntity<CampaignResponse> getCampaign(
            @PathVariable Long campaignId) {

        return ResponseEntity.ok(
                campaignService.getCampaign(campaignId));
    }

    @DeleteMapping("/{campaignId}")
    public ResponseEntity<Void> deleteCampaign(
            @PathVariable Long campaignId) {

        campaignService.deleteCampaign(campaignId);

        return ResponseEntity.noContent().build();
    }

    /**
     * Unified "get all" / search / filter / pagination / sorting endpoint.
     * Every filter parameter is optional. Example:
     * {@code GET /api/fundraising/campaigns?keyword=health&campaignStatus=ACTIVE&page=0&size=20&sort=startDate,desc}
     */
    @GetMapping
    public ResponseEntity<PageResponse<CampaignResponse>> searchCampaigns(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) CampaignStatus campaignStatus,
            @RequestParam(required = false) String campaignCategory,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDateTo,
            @PageableDefault(size = 20, sort = "startDate") Pageable pageable) {

        return ResponseEntity.ok(
                campaignService.searchCampaigns(keyword, campaignStatus, campaignCategory, startDateFrom, startDateTo, pageable));
    }

    // ============================================================
    // GOAL TRACKING
    // ============================================================

    @GetMapping("/{campaignId}/goal")
    public ResponseEntity<GoalProgressResponse> getGoalProgress(
            @PathVariable Long campaignId) {

        return ResponseEntity.ok(
                campaignService.getGoalProgress(campaignId));
    }

    @PutMapping("/{campaignId}/goal")
    public ResponseEntity<GoalProgressResponse> updateGoal(
            @PathVariable Long campaignId,
            @Valid @RequestBody UpdateGoalRequest request) {

        return ResponseEntity.ok(
                campaignService.updateGoal(campaignId, request));
    }

    @GetMapping("/{campaignId}/statistics")
    public ResponseEntity<CampaignStatisticsResponse> getCampaignStatistics(
            @PathVariable Long campaignId) {

        return ResponseEntity.ok(
                campaignService.getCampaignStatistics(campaignId));
    }
}
