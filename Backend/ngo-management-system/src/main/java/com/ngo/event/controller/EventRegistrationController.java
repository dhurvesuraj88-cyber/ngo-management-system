package com.ngo.event.controller;

import com.ngo.event.common.PageResponse;
import com.ngo.event.dto.request.CreateRegistrationRequest;
import com.ngo.event.dto.request.UpdateRegistrationRequest;
import com.ngo.event.dto.response.RegistrationResponse;
import com.ngo.event.entity.enums.RegistrationStatus;
import com.ngo.event.service.EventRegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * REST API for participant registrations against a given {@code Event}.
 */
@RestController
@RequestMapping("/api/events/{eventId}/registrations")
@RequiredArgsConstructor
@Validated
public class EventRegistrationController {

    private final EventRegistrationService registrationService;

    @PostMapping
    public ResponseEntity<RegistrationResponse> createRegistration(
            @PathVariable Long eventId,
            @Valid @RequestBody CreateRegistrationRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(registrationService.createRegistration(eventId, request));
    }

    @PutMapping("/{registrationId}")
    public ResponseEntity<RegistrationResponse> updateRegistration(
            @PathVariable Long eventId,
            @PathVariable Long registrationId,
            @Valid @RequestBody UpdateRegistrationRequest request) {

        return ResponseEntity.ok(
                registrationService.updateRegistration(eventId, registrationId, request));
    }

    @GetMapping("/{registrationId}")
    public ResponseEntity<RegistrationResponse> getRegistration(
            @PathVariable Long eventId,
            @PathVariable Long registrationId) {

        return ResponseEntity.ok(
                registrationService.getRegistration(eventId, registrationId));
    }

    @GetMapping
    public ResponseEntity<PageResponse<RegistrationResponse>> getAllRegistrations(
            @PathVariable Long eventId,
            @RequestParam(required = false) RegistrationStatus registrationStatus,
            @PageableDefault(size = 20, sort = "registrationDate") Pageable pageable) {

        return ResponseEntity.ok(
                registrationService.getAllRegistrations(eventId, registrationStatus, pageable));
    }

    @DeleteMapping("/{registrationId}")
    public ResponseEntity<Void> deleteRegistration(
            @PathVariable Long eventId,
            @PathVariable Long registrationId) {

        registrationService.deleteRegistration(eventId, registrationId);

        return ResponseEntity.noContent().build();
    }
}
