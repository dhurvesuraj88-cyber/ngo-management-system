package com.ngo.event.controller;

import com.ngo.event.common.PageResponse;
import com.ngo.event.dto.request.CreateInvitationRequest;
import com.ngo.event.dto.request.UpdateInvitationRequest;
import com.ngo.event.dto.response.InvitationResponse;
import com.ngo.event.entity.enums.InvitationStatus;
import com.ngo.event.service.EventInvitationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * REST API for invitations extended to prospective participants of a
 * given {@code Event}.
 */
@RestController
@RequestMapping("/api/events/{eventId}/invitations")
@RequiredArgsConstructor
@Validated
public class EventInvitationController {

    private final EventInvitationService invitationService;

    @PostMapping
    public ResponseEntity<InvitationResponse> createInvitation(
            @PathVariable Long eventId,
            @Valid @RequestBody CreateInvitationRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(invitationService.createInvitation(eventId, request));
    }

    @PutMapping("/{invitationId}")
    public ResponseEntity<InvitationResponse> updateInvitation(
            @PathVariable Long eventId,
            @PathVariable Long invitationId,
            @Valid @RequestBody UpdateInvitationRequest request) {

        return ResponseEntity.ok(
                invitationService.updateInvitation(eventId, invitationId, request));
    }

    @GetMapping("/{invitationId}")
    public ResponseEntity<InvitationResponse> getInvitation(
            @PathVariable Long eventId,
            @PathVariable Long invitationId) {

        return ResponseEntity.ok(
                invitationService.getInvitation(eventId, invitationId));
    }

    @GetMapping
    public ResponseEntity<PageResponse<InvitationResponse>> getAllInvitations(
            @PathVariable Long eventId,
            @RequestParam(required = false) InvitationStatus invitationStatus,
            @PageableDefault(size = 20, sort = "invitationDate") Pageable pageable) {

        return ResponseEntity.ok(
                invitationService.getAllInvitations(eventId, invitationStatus, pageable));
    }

    @DeleteMapping("/{invitationId}")
    public ResponseEntity<Void> deleteInvitation(
            @PathVariable Long eventId,
            @PathVariable Long invitationId) {

        invitationService.deleteInvitation(eventId, invitationId);

        return ResponseEntity.noContent().build();
    }
}
