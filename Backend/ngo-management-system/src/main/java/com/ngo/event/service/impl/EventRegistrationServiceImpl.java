package com.ngo.event.service.impl;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.event.common.PageResponse;
import com.ngo.event.dto.request.CreateRegistrationRequest;
import com.ngo.event.dto.request.UpdateRegistrationRequest;
import com.ngo.event.dto.response.RegistrationResponse;
import com.ngo.event.entity.Event;
import com.ngo.event.entity.EventRegistration;
import com.ngo.event.entity.enums.RegistrationStatus;
import com.ngo.event.exception.BusinessRuleViolationException;
import com.ngo.event.exception.DuplicateResourceException;
import com.ngo.event.exception.ResourceNotFoundException;
import com.ngo.event.mapper.EventRegistrationMapper;
import com.ngo.event.repository.EventRegistrationRepository;
import com.ngo.event.repository.EventRepository;
import com.ngo.event.service.EventRegistrationService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class EventRegistrationServiceImpl implements EventRegistrationService {

    private final EventRepository eventRepository;
    private final EventRegistrationRepository registrationRepository;
    private final EventRegistrationMapper registrationMapper;

    // ============================================================
    // PRIVATE HELPER
    // ============================================================

    private Event getEventEntity(Long eventId) {

        return eventRepository.findByIdAndDeletedFalse(eventId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Event", eventId));
    }

    private EventRegistration getRegistrationEntity(Long eventId, Long registrationId) {

        return registrationRepository.findByEventIdAndIdAndDeletedFalse(eventId, registrationId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Registration", registrationId));
    }

    // ============================================================
    // REGISTRATION CRUD
    // ============================================================

    @Override
    public RegistrationResponse createRegistration(Long eventId, CreateRegistrationRequest request) {

        Event event = getEventEntity(eventId);

        if (registrationRepository.existsByEventIdAndEmailAndDeletedFalse(eventId, request.getEmail())) {
            throw DuplicateResourceException.forField("Registration", "email", request.getEmail());
        }

        if (event.getRegistrationDeadline() != null
                && LocalDate.now().isAfter(event.getRegistrationDeadline())) {
            throw new BusinessRuleViolationException(
                    "Registration deadline for this event has passed.");
        }

        EventRegistration registration = registrationMapper.toEntity(request);
        registration.setEvent(event);

        if (registration.getRegistrationStatus() == null) {
            registration.setRegistrationStatus(RegistrationStatus.REGISTERED);
        }

        // Auto-waitlist once the event's maximum participant capacity is reached,
        // rather than rejecting the registration outright.
        if (registration.getRegistrationStatus() == RegistrationStatus.REGISTERED
                && event.getMaximumParticipants() != null) {

            long activeRegistrations = registrationRepository.countByEventIdAndDeletedFalse(eventId);

            if (activeRegistrations >= event.getMaximumParticipants()) {
                registration.setRegistrationStatus(RegistrationStatus.WAITLISTED);
            }
        }

        registration = registrationRepository.save(registration);

        return registrationMapper.toResponse(registration);
    }

    @Override
    public RegistrationResponse updateRegistration(Long eventId, Long registrationId, UpdateRegistrationRequest request) {

        getEventEntity(eventId);

        EventRegistration registration = getRegistrationEntity(eventId, registrationId);

        if (request.getEmail() != null
                && !request.getEmail().equals(registration.getEmail())
                && registrationRepository.existsByEventIdAndEmailAndDeletedFalse(eventId, request.getEmail())) {

            throw DuplicateResourceException.forField("Registration", "email", request.getEmail());
        }

        registrationMapper.updateEntity(request, registration);

        registration = registrationRepository.save(registration);

        return registrationMapper.toResponse(registration);
    }

    @Override
    @Transactional(readOnly = true)
    public RegistrationResponse getRegistration(Long eventId, Long registrationId) {

        getEventEntity(eventId);

        return registrationMapper.toResponse(getRegistrationEntity(eventId, registrationId));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<RegistrationResponse> getAllRegistrations(Long eventId, RegistrationStatus registrationStatus, Pageable pageable) {

        getEventEntity(eventId);

        Page<EventRegistration> page = registrationStatus != null
                ? registrationRepository.findByEventIdAndRegistrationStatusAndDeletedFalse(eventId, registrationStatus, pageable)
                : registrationRepository.findByEventIdAndDeletedFalse(eventId, pageable);

        return PageResponse.from(page.map(registrationMapper::toResponse));
    }

    @Override
    public void deleteRegistration(Long eventId, Long registrationId) {

        getEventEntity(eventId);

        EventRegistration registration = getRegistrationEntity(eventId, registrationId);

        registration.setDeleted(true);

        registrationRepository.save(registration);
    }
}
