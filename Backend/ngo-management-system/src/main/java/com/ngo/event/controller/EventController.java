package com.ngo.event.controller;

import com.ngo.event.common.PageResponse;
import com.ngo.event.dto.request.CreateEventRequest;
import com.ngo.event.dto.request.UpdateEventRequest;
import com.ngo.event.dto.response.EventResponse;
import com.ngo.event.entity.enums.EventStatus;
import com.ngo.event.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

/**
 * REST API for the {@code Event} aggregate root: planning-level CRUD
 * plus a unified search/filter/pagination/sorting endpoint.
 */
@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
@Validated
public class EventController {

    private final EventService eventService;

    @PostMapping
    public ResponseEntity<EventResponse> createEvent(
            @Valid @RequestBody CreateEventRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(eventService.createEvent(request));
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<EventResponse> updateEvent(
            @PathVariable Long eventId,
            @Valid @RequestBody UpdateEventRequest request) {

        return ResponseEntity.ok(
                eventService.updateEvent(eventId, request));
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<EventResponse> getEvent(
            @PathVariable Long eventId) {

        return ResponseEntity.ok(
                eventService.getEvent(eventId));
    }

    @DeleteMapping("/{eventId}")
    public ResponseEntity<Void> deleteEvent(
            @PathVariable Long eventId) {

        eventService.deleteEvent(eventId);

        return ResponseEntity.noContent().build();
    }

    /**
     * Unified "get all" / search / filter / pagination / sorting endpoint.
     * Every filter parameter is optional. Example:
     * {@code GET /api/events?keyword=health&eventStatus=SCHEDULED&page=0&size=20&sort=startDate,asc}
     */
    @GetMapping
    public ResponseEntity<PageResponse<EventResponse>> searchEvents(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) EventStatus eventStatus,
            @RequestParam(required = false) String eventCategory,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDateTo,
            @PageableDefault(size = 20, sort = "startDate") Pageable pageable) {

        return ResponseEntity.ok(
                eventService.searchEvents(keyword, eventStatus, eventCategory, city, startDateFrom, startDateTo, pageable));
    }
}
