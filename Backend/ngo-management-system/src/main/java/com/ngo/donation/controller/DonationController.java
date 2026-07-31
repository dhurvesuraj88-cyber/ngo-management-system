package com.ngo.donation.controller;

import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.ngo.donation.dto.request.CreateDonationRequest;
import com.ngo.donation.dto.request.DonationSearchRequest;
import com.ngo.donation.dto.request.UpdateDonationRequest;
import com.ngo.donation.dto.response.Donation80GReceiptResponse;
import com.ngo.donation.dto.response.DonationCertificateResponse;
import com.ngo.donation.dto.response.DonationReceiptResponse;
import com.ngo.donation.dto.response.DonationResponse;
import com.ngo.donation.dto.response.PagedResponse;
import com.ngo.donation.service.DonationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/ngos/{ngoId}/donations")
@RequiredArgsConstructor
@Validated
public class DonationController {

    private final DonationService donationService;

    // ==========================
    // Donation CRUD

    @PostMapping
    public ResponseEntity<DonationResponse> createDonation(
            @PathVariable Long ngoId,
            @Valid @RequestBody CreateDonationRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(donationService.createDonation(ngoId, request));
    }

    @PutMapping("/{donationId}")
    public ResponseEntity<DonationResponse> updateDonation(
            @PathVariable Long ngoId,
            @PathVariable Long donationId,
            @Valid @RequestBody UpdateDonationRequest request) {

        return ResponseEntity.ok(
                donationService.updateDonation(ngoId, donationId, request));
    }

    @GetMapping("/{donationId}")
    public ResponseEntity<DonationResponse> getDonation(
            @PathVariable Long ngoId,
            @PathVariable Long donationId) {

        return ResponseEntity.ok(
                donationService.getDonation(ngoId, donationId));
    }

    @GetMapping
    public ResponseEntity<List<DonationResponse>> getAllDonations(
            @PathVariable Long ngoId) {

        return ResponseEntity.ok(
                donationService.getAllDonations(ngoId));
    }

    @DeleteMapping("/{donationId}")
    public ResponseEntity<Void> deleteDonation(
            @PathVariable Long ngoId,
            @PathVariable Long donationId) {

        donationService.deleteDonation(ngoId, donationId);

        return ResponseEntity.noContent().build();
    }
    // ==========================

    // ==========================
    // Search & Filter

    @GetMapping("/search")
    public ResponseEntity<PagedResponse<DonationResponse>> searchDonations(
            @PathVariable Long ngoId,
            DonationSearchRequest request) {

        return ResponseEntity.ok(
                donationService.searchDonations(ngoId, request));
    }
    // ==========================

    // ==========================
  
    // ==========================

    // ==========================
    // 80G Receipt

    // ==========================

    // ==========================
    // Donation Certificate


    // ==========================
}
