package com.ngo.donation.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ngo.donation.dto.response.DashboardStatsResponse;
import com.ngo.donation.service.DonationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/ngos/{ngoId}/donations/dashboard")
@RequiredArgsConstructor
public class DonationDashboardController {

    private final DonationService donationService;

    @GetMapping
    public ResponseEntity<DashboardStatsResponse> getDashboardStats(@PathVariable Long ngoId) {

        return ResponseEntity.ok(donationService.getDashboardStats(ngoId));
    }
}
