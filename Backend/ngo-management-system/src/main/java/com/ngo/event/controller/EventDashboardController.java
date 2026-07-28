package com.ngo.event.controller;

import com.ngo.event.dto.response.EventDashboardResponse;
import com.ngo.event.dto.response.EventWiseSummaryResponse;
import com.ngo.event.service.EventDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST API for the Event Management dashboard: organization-wide
 * totals and per-event summaries.
 */
@RestController
@RequestMapping("/api/events/dashboard")
@RequiredArgsConstructor
@Validated
public class EventDashboardController {

    private final EventDashboardService dashboardService;

    @GetMapping
    public ResponseEntity<EventDashboardResponse> getDashboard() {

        return ResponseEntity.ok(
                dashboardService.getDashboard());
    }

    @GetMapping("/{eventId}/summary")
    public ResponseEntity<EventWiseSummaryResponse> getEventSummary(
            @PathVariable Long eventId) {

        return ResponseEntity.ok(
                dashboardService.getEventSummary(eventId));
    }
}
