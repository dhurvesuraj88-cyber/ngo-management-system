package com.ngo.event.controller;

import com.ngo.event.dto.response.AttendanceResponse;
import com.ngo.event.service.EventAttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Read-only endpoint listing every attendance record across all of an
 * event's registrations. Kept separate from {@link EventAttendanceController},
 * which is nested under a single registration, since this one spans
 * the whole event.
 */
@RestController
@RequestMapping("/api/events/{eventId}/attendance")
@RequiredArgsConstructor
@Validated
public class EventAttendanceSummaryController {

    private final EventAttendanceService attendanceService;

    @GetMapping
    public ResponseEntity<List<AttendanceResponse>> getAllAttendanceForEvent(
            @PathVariable Long eventId) {

        return ResponseEntity.ok(
                attendanceService.getAllAttendanceForEvent(eventId));
    }
}
