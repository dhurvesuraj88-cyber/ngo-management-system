package com.ngo.donation.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.ngo.donation.dto.request.CreateRecurringScheduleRequest;
import com.ngo.donation.dto.request.UpdateRecurringScheduleRequest;
import com.ngo.donation.dto.response.RecurringScheduleResponse;
import com.ngo.donation.service.DonationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/ngos/{ngoId}/recurring-donations")
@RequiredArgsConstructor
@Validated
public class RecurringScheduleController {

    private final DonationService donationService;

    @PostMapping
    public ResponseEntity<RecurringScheduleResponse> createRecurringSchedule(
            @PathVariable Long ngoId,
            @Valid @RequestBody CreateRecurringScheduleRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(donationService.createRecurringSchedule(ngoId, request));
    }

    @PutMapping("/{scheduleId}")
    public ResponseEntity<RecurringScheduleResponse> updateRecurringSchedule(
            @PathVariable Long ngoId,
            @PathVariable Long scheduleId,
            @Valid @RequestBody UpdateRecurringScheduleRequest request) {

        return ResponseEntity.ok(
                donationService.updateRecurringSchedule(ngoId, scheduleId, request));
    }

    @GetMapping("/{scheduleId}")
    public ResponseEntity<RecurringScheduleResponse> getRecurringSchedule(
            @PathVariable Long ngoId,
            @PathVariable Long scheduleId) {

        return ResponseEntity.ok(
                donationService.getRecurringSchedule(ngoId, scheduleId));
    }

    @GetMapping
    public ResponseEntity<List<RecurringScheduleResponse>> getAllRecurringSchedules(
            @PathVariable Long ngoId) {

        return ResponseEntity.ok(
                donationService.getAllRecurringSchedules(ngoId));
    }

    @DeleteMapping("/{scheduleId}")
    public ResponseEntity<Void> deleteRecurringSchedule(
            @PathVariable Long ngoId,
            @PathVariable Long scheduleId) {

        donationService.deleteRecurringSchedule(ngoId, scheduleId);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{scheduleId}/pause")
    public ResponseEntity<RecurringScheduleResponse> pauseRecurringSchedule(
            @PathVariable Long ngoId,
            @PathVariable Long scheduleId) {

        return ResponseEntity.ok(
                donationService.pauseRecurringSchedule(ngoId, scheduleId));
    }

    @PostMapping("/{scheduleId}/resume")
    public ResponseEntity<RecurringScheduleResponse> resumeRecurringSchedule(
            @PathVariable Long ngoId,
            @PathVariable Long scheduleId) {

        return ResponseEntity.ok(
                donationService.resumeRecurringSchedule(ngoId, scheduleId));
    }

    @PostMapping("/{scheduleId}/cancel")
    public ResponseEntity<RecurringScheduleResponse> cancelRecurringSchedule(
            @PathVariable Long ngoId,
            @PathVariable Long scheduleId) {

        return ResponseEntity.ok(
                donationService.cancelRecurringSchedule(ngoId, scheduleId));
    }
}
