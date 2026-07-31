package com.ngo.donation.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ngo.donation.service.DonationService;

import lombok.RequiredArgsConstructor;

/**
 * Operations endpoint for the recurring donation cycle, independent of
 * any single NGO since {@link com.ngo.donation.service.DonationService#processDueRecurringSchedules()}
 * runs across all NGOs. {@code RecurringDonationScheduler} calls the
 * same service method automatically every day; this endpoint exists so
 * an operator can trigger the same run on demand (e.g. after fixing a
 * misconfigured schedule) without waiting for the next cron tick.
 */
@RestController
@RequestMapping("/api/donations/recurring")
@RequiredArgsConstructor
public class RecurringDonationAdminController {

    private final DonationService donationService;

    @PostMapping("/process-due")
    public ResponseEntity<Map<String, Integer>> processDueSchedules() {

        int generatedCount = donationService.processDueRecurringSchedules();

        return ResponseEntity.ok(Map.of("donationsGenerated", generatedCount));
    }
}
