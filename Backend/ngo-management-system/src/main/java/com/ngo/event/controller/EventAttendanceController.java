package com.ngo.event.controller;

import com.ngo.event.dto.request.CreateAttendanceRequest;
import com.ngo.event.dto.request.UpdateAttendanceRequest;
import com.ngo.event.dto.response.AttendanceResponse;
import com.ngo.event.service.EventAttendanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * REST API for attendance records, nested under the participant's
 * registration since attendance is tracked one-per-registration.
 */
@RestController
@RequestMapping("/api/events/{eventId}/registrations/{registrationId}/attendance")
@RequiredArgsConstructor
@Validated
public class EventAttendanceController {

    private final EventAttendanceService attendanceService;

    @PostMapping
    public ResponseEntity<AttendanceResponse> createAttendance(
            @PathVariable Long eventId,
            @PathVariable Long registrationId,
            @Valid @RequestBody CreateAttendanceRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(attendanceService.createAttendance(eventId, registrationId, request));
    }

    @PutMapping
    public ResponseEntity<AttendanceResponse> updateAttendance(
            @PathVariable Long eventId,
            @PathVariable Long registrationId,
            @Valid @RequestBody UpdateAttendanceRequest request) {

        return ResponseEntity.ok(
                attendanceService.updateAttendance(eventId, registrationId, request));
    }

    @GetMapping
    public ResponseEntity<AttendanceResponse> getAttendance(
            @PathVariable Long eventId,
            @PathVariable Long registrationId) {

        return ResponseEntity.ok(
                attendanceService.getAttendance(eventId, registrationId));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAttendance(
            @PathVariable Long eventId,
            @PathVariable Long registrationId) {

        attendanceService.deleteAttendance(eventId, registrationId);

        return ResponseEntity.noContent().build();
    }
}
