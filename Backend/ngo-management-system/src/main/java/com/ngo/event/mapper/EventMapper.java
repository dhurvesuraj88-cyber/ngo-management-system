package com.ngo.event.mapper;

import com.ngo.event.dto.request.CreateEventRequest;
import com.ngo.event.dto.request.UpdateEventRequest;
import com.ngo.event.dto.response.EventResponse;
import com.ngo.event.entity.Event;
import com.ngo.event.entity.enums.EventStatus;
import org.springframework.stereotype.Component;

@Component
public class EventMapper {

    public Event toEntity(CreateEventRequest request) {

        if (request == null) {
            return null;
        }

        return Event.builder()
                .eventCode(request.getEventCode())
                .eventName(request.getEventName())
                .eventDescription(request.getEventDescription())
                .eventCategory(request.getEventCategory())
                .eventType(request.getEventType())
                .organizerName(request.getOrganizerName())
                .organizerEmail(request.getOrganizerEmail())
                .organizerPhone(request.getOrganizerPhone())
                .venueName(request.getVenueName())
                .venueAddress(request.getVenueAddress())
                .city(request.getCity())
                .state(request.getState())
                .country(request.getCountry())
                .postalCode(request.getPostalCode())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .registrationDeadline(request.getRegistrationDeadline())
                .maximumParticipants(request.getMaximumParticipants())
                .eventStatus(request.getEventStatus() != null ? request.getEventStatus() : EventStatus.DRAFT)
                .remarks(request.getRemarks())
                .build();
    }

    public void updateEntity(UpdateEventRequest request, Event entity) {

        if (request == null || entity == null) {
            return;
        }

        if (request.getEventCode() != null) {
            entity.setEventCode(request.getEventCode());
        }
        if (request.getEventName() != null) {
            entity.setEventName(request.getEventName());
        }
        if (request.getEventDescription() != null) {
            entity.setEventDescription(request.getEventDescription());
        }
        if (request.getEventCategory() != null) {
            entity.setEventCategory(request.getEventCategory());
        }
        if (request.getEventType() != null) {
            entity.setEventType(request.getEventType());
        }
        if (request.getOrganizerName() != null) {
            entity.setOrganizerName(request.getOrganizerName());
        }
        if (request.getOrganizerEmail() != null) {
            entity.setOrganizerEmail(request.getOrganizerEmail());
        }
        if (request.getOrganizerPhone() != null) {
            entity.setOrganizerPhone(request.getOrganizerPhone());
        }
        if (request.getVenueName() != null) {
            entity.setVenueName(request.getVenueName());
        }
        if (request.getVenueAddress() != null) {
            entity.setVenueAddress(request.getVenueAddress());
        }
        if (request.getCity() != null) {
            entity.setCity(request.getCity());
        }
        if (request.getState() != null) {
            entity.setState(request.getState());
        }
        if (request.getCountry() != null) {
            entity.setCountry(request.getCountry());
        }
        if (request.getPostalCode() != null) {
            entity.setPostalCode(request.getPostalCode());
        }
        if (request.getStartDate() != null) {
            entity.setStartDate(request.getStartDate());
        }
        if (request.getEndDate() != null) {
            entity.setEndDate(request.getEndDate());
        }
        if (request.getStartTime() != null) {
            entity.setStartTime(request.getStartTime());
        }
        if (request.getEndTime() != null) {
            entity.setEndTime(request.getEndTime());
        }
        if (request.getRegistrationDeadline() != null) {
            entity.setRegistrationDeadline(request.getRegistrationDeadline());
        }
        if (request.getMaximumParticipants() != null) {
            entity.setMaximumParticipants(request.getMaximumParticipants());
        }
        if (request.getEventStatus() != null) {
            entity.setEventStatus(request.getEventStatus());
        }
        if (request.getRemarks() != null) {
            entity.setRemarks(request.getRemarks());
        }
    }

    public EventResponse toResponse(Event entity) {

        if (entity == null) {
            return null;
        }

        return EventResponse.builder()
                .id(entity.getId())
                .eventCode(entity.getEventCode())
                .eventName(entity.getEventName())
                .eventDescription(entity.getEventDescription())
                .eventCategory(entity.getEventCategory())
                .eventType(entity.getEventType())
                .organizerName(entity.getOrganizerName())
                .organizerEmail(entity.getOrganizerEmail())
                .organizerPhone(entity.getOrganizerPhone())
                .venueName(entity.getVenueName())
                .venueAddress(entity.getVenueAddress())
                .city(entity.getCity())
                .state(entity.getState())
                .country(entity.getCountry())
                .postalCode(entity.getPostalCode())
                .startDate(entity.getStartDate())
                .endDate(entity.getEndDate())
                .startTime(entity.getStartTime())
                .endTime(entity.getEndTime())
                .registrationDeadline(entity.getRegistrationDeadline())
                .maximumParticipants(entity.getMaximumParticipants())
                .eventStatus(entity.getEventStatus())
                .remarks(entity.getRemarks())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
