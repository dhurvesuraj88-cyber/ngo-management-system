package com.ngo.event.service;

import com.ngo.event.common.PageResponse;
import com.ngo.event.dto.request.CreateEventRequest;
import com.ngo.event.dto.request.UpdateEventRequest;
import com.ngo.event.dto.response.EventResponse;
import com.ngo.event.entity.enums.EventStatus;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface EventService {

    EventResponse createEvent(CreateEventRequest request);

    EventResponse updateEvent(Long eventId, UpdateEventRequest request);

    EventResponse getEvent(Long eventId);

    void deleteEvent(Long eventId);

    /**
     * Unified search/filter/pagination/sorting entry point for events.
     * Every parameter is optional; omitted filters are simply not applied.
     *
     * @param keyword       free-text match against event name, code, and organizer name
     * @param eventStatus   exact event status filter
     * @param eventCategory exact (case-insensitive) event category filter
     * @param city          exact (case-insensitive) city filter
     * @param startDateFrom lower bound (inclusive) on start date
     * @param startDateTo   upper bound (inclusive) on start date
     * @param pageable      page number/size and sort, resolved from request parameters
     */
    PageResponse<EventResponse> searchEvents(String keyword,
                                              EventStatus eventStatus,
                                              String eventCategory,
                                              String city,
                                              LocalDate startDateFrom,
                                              LocalDate startDateTo,
                                              Pageable pageable);
}
