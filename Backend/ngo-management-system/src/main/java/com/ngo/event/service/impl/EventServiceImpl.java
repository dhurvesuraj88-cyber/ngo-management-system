package com.ngo.event.service.impl;

import com.ngo.event.common.PageResponse;
import com.ngo.event.dto.request.CreateEventRequest;
import com.ngo.event.dto.request.UpdateEventRequest;
import com.ngo.event.dto.response.EventResponse;
import com.ngo.event.entity.Event;
import com.ngo.event.entity.enums.EventStatus;
import com.ngo.event.exception.BusinessRuleViolationException;
import com.ngo.event.exception.DuplicateResourceException;
import com.ngo.event.exception.ResourceNotFoundException;
import com.ngo.event.mapper.EventMapper;
import com.ngo.event.repository.EventRepository;
import com.ngo.event.service.EventService;
import com.ngo.event.util.EventSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@Transactional
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    private final EventMapper eventMapper;

    // ============================================================
    // PRIVATE HELPER
    // ============================================================

    private Event getEventEntity(Long eventId) {

        return eventRepository.findByIdAndDeletedFalse(eventId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Event", eventId));
    }

    // ============================================================
    // EVENT CRUD
    // ============================================================

    @Override
    public EventResponse createEvent(CreateEventRequest request) {

        if (eventRepository.existsByEventCode(request.getEventCode())) {
            throw DuplicateResourceException.forField("Event", "eventCode", request.getEventCode());
        }

        if (request.getEndDate() != null && request.getStartDate() != null
                && request.getEndDate().isBefore(request.getStartDate())) {
            throw new BusinessRuleViolationException(
                    "End date cannot be before start date.");
        }

        Event event = eventMapper.toEntity(request);

        event = eventRepository.save(event);

        return eventMapper.toResponse(event);
    }

    @Override
    public EventResponse updateEvent(Long eventId, UpdateEventRequest request) {

        Event event = getEventEntity(eventId);

        if (request.getEventCode() != null
                && !request.getEventCode().equals(event.getEventCode())
                && eventRepository.existsByEventCode(request.getEventCode())) {

            throw DuplicateResourceException.forField("Event", "eventCode", request.getEventCode());
        }

        LocalDate effectiveStartDate = request.getStartDate() != null ? request.getStartDate() : event.getStartDate();
        LocalDate effectiveEndDate = request.getEndDate() != null ? request.getEndDate() : event.getEndDate();

        if (effectiveEndDate != null && effectiveStartDate != null && effectiveEndDate.isBefore(effectiveStartDate)) {
            throw new BusinessRuleViolationException(
                    "End date cannot be before start date.");
        }

        eventMapper.updateEntity(request, event);

        event = eventRepository.save(event);

        return eventMapper.toResponse(event);
    }

    @Override
    @Transactional(readOnly = true)
    public EventResponse getEvent(Long eventId) {

        return eventMapper.toResponse(getEventEntity(eventId));
    }

    @Override
    public void deleteEvent(Long eventId) {

        Event event = getEventEntity(eventId);

        event.setDeleted(true);

        eventRepository.save(event);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<EventResponse> searchEvents(String keyword,
                                                      EventStatus eventStatus,
                                                      String eventCategory,
                                                      String city,
                                                      LocalDate startDateFrom,
                                                      LocalDate startDateTo,
                                                      Pageable pageable) {

        Page<Event> page = eventRepository.findAll(
                EventSpecifications.build(keyword, eventStatus, eventCategory, city, startDateFrom, startDateTo),
                pageable);

        return PageResponse.from(page.map(eventMapper::toResponse));
    }
}
