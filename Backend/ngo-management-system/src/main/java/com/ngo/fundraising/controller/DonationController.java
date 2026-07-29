package com.ngo.fundraising.controller;

import com.ngo.fundraising.common.PageResponse;
import com.ngo.fundraising.dto.request.CreateDonationRequest;
import com.ngo.fundraising.dto.request.UpdateDonationRequest;
import com.ngo.fundraising.dto.response.DonationResponse;
import com.ngo.fundraising.entity.enums.PaymentStatus;
import com.ngo.fundraising.service.DonationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * REST API for donations made toward a given {@code Campaign}.
 */
@RestController
@RequestMapping("/api/fundraising/campaigns/{campaignId}/donations")
@RequiredArgsConstructor
@Validated
public class DonationController {

    private final DonationService donationService;

    @PostMapping
    public ResponseEntity<DonationResponse> createDonation(
            @PathVariable Long campaignId,
            @Valid @RequestBody CreateDonationRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(donationService.createDonation(campaignId, request));
    }

    @PutMapping("/{donationId}")
    public ResponseEntity<DonationResponse> updateDonation(
            @PathVariable Long campaignId,
            @PathVariable Long donationId,
            @Valid @RequestBody UpdateDonationRequest request) {

        return ResponseEntity.ok(
                donationService.updateDonation(campaignId, donationId, request));
    }

    @GetMapping("/{donationId}")
    public ResponseEntity<DonationResponse> getDonation(
            @PathVariable Long campaignId,
            @PathVariable Long donationId) {

        return ResponseEntity.ok(
                donationService.getDonation(campaignId, donationId));
    }

    @GetMapping
    public ResponseEntity<PageResponse<DonationResponse>> getAllDonations(
            @PathVariable Long campaignId,
            @RequestParam(required = false) PaymentStatus paymentStatus,
            @PageableDefault(size = 20, sort = "donationDate") Pageable pageable) {

        return ResponseEntity.ok(
                donationService.getAllDonations(campaignId, paymentStatus, pageable));
    }

    @DeleteMapping("/{donationId}")
    public ResponseEntity<Void> deleteDonation(
            @PathVariable Long campaignId,
            @PathVariable Long donationId) {

        donationService.deleteDonation(campaignId, donationId);

        return ResponseEntity.noContent().build();
    }
}
