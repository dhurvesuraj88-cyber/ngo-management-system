package com.ngo.fundraising.controller;

import com.ngo.fundraising.dto.request.CreateSocialSharingRequest;
import com.ngo.fundraising.dto.request.UpdateSocialSharingRequest;
import com.ngo.fundraising.dto.response.SocialShareStatisticsResponse;
import com.ngo.fundraising.dto.response.SocialSharingResponse;
import com.ngo.fundraising.service.SocialSharingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * REST API for a campaign's social media sharing configuration and
 * share-count tracking.
 */
@RestController
@RequestMapping("/api/fundraising/campaigns/{campaignId}/social")
@RequiredArgsConstructor
@Validated
public class SocialSharingController {

    private final SocialSharingService socialSharingService;

    @PostMapping
    public ResponseEntity<SocialSharingResponse> createSocialSharing(
            @PathVariable Long campaignId,
            @Valid @RequestBody CreateSocialSharingRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(socialSharingService.createSocialSharing(campaignId, request));
    }

    @PutMapping
    public ResponseEntity<SocialSharingResponse> updateSocialSharing(
            @PathVariable Long campaignId,
            @Valid @RequestBody UpdateSocialSharingRequest request) {

        return ResponseEntity.ok(
                socialSharingService.updateSocialSharing(campaignId, request));
    }

    @GetMapping
    public ResponseEntity<SocialSharingResponse> getSocialSharing(
            @PathVariable Long campaignId) {

        return ResponseEntity.ok(
                socialSharingService.getSocialSharing(campaignId));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteSocialSharing(
            @PathVariable Long campaignId) {

        socialSharingService.deleteSocialSharing(campaignId);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/share")
    public ResponseEntity<SocialSharingResponse> recordShare(
            @PathVariable Long campaignId) {

        return ResponseEntity.ok(
                socialSharingService.recordShare(campaignId));
    }

    @GetMapping("/statistics")
    public ResponseEntity<SocialShareStatisticsResponse> getSocialShareStatistics(
            @PathVariable Long campaignId) {

        return ResponseEntity.ok(
                socialSharingService.getSocialShareStatistics(campaignId));
    }
}
