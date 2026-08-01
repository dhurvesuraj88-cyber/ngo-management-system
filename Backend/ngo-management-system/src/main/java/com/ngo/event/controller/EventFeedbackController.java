package com.ngo.event.controller;

import com.ngo.event.common.PageResponse;
import com.ngo.event.dto.request.CreateFeedbackRequest;
import com.ngo.event.dto.request.UpdateFeedbackRequest;
import com.ngo.event.dto.response.FeedbackResponse;
import com.ngo.event.service.EventFeedbackService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * REST API for participant feedback submitted against a given
 * {@code Event}.
 */
@RestController
@RequestMapping("/api/events/{eventId}/feedback")
@RequiredArgsConstructor
@Validated
public class EventFeedbackController {

    private final EventFeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<FeedbackResponse> createFeedback(
            @PathVariable Long eventId,
            @Valid @RequestBody CreateFeedbackRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(feedbackService.createFeedback(eventId, request));
    }

    @PutMapping("/{feedbackId}")
    public ResponseEntity<FeedbackResponse> updateFeedback(
            @PathVariable Long eventId,
            @PathVariable Long feedbackId,
            @Valid @RequestBody UpdateFeedbackRequest request) {

        return ResponseEntity.ok(
                feedbackService.updateFeedback(eventId, feedbackId, request));
    }

    @GetMapping("/{feedbackId}")
    public ResponseEntity<FeedbackResponse> getFeedback(
            @PathVariable Long eventId,
            @PathVariable Long feedbackId) {

        return ResponseEntity.ok(
                feedbackService.getFeedback(eventId, feedbackId));
    }

    @GetMapping
    public ResponseEntity<PageResponse<FeedbackResponse>> getAllFeedback(
            @PathVariable Long eventId,
            @PageableDefault(size = 20, sort = "submittedDate") Pageable pageable) {

        return ResponseEntity.ok(
                feedbackService.getAllFeedback(eventId, pageable));
    }

    @DeleteMapping("/{feedbackId}")
    public ResponseEntity<Void> deleteFeedback(
            @PathVariable Long eventId,
            @PathVariable Long feedbackId) {

        feedbackService.deleteFeedback(eventId, feedbackId);

        return ResponseEntity.noContent().build();
    }
}
