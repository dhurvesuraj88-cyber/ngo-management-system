package com.ngo.event.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.event.common.PageResponse;
import com.ngo.event.dto.request.CreateInvitationRequest;
import com.ngo.event.dto.request.UpdateInvitationRequest;
import com.ngo.event.dto.response.InvitationResponse;
import com.ngo.event.entity.Event;
import com.ngo.event.entity.EventInvitation;
import com.ngo.event.entity.enums.InvitationStatus;
import com.ngo.event.exception.DuplicateResourceException;
import com.ngo.event.exception.ResourceNotFoundException;
import com.ngo.event.mapper.EventInvitationMapper;
import com.ngo.event.repository.EventInvitationRepository;
import com.ngo.event.repository.EventRepository;
import com.ngo.event.service.EventInvitationService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class EventInvitationServiceImpl implements EventInvitationService {

    private final EventRepository eventRepository;
    private final EventInvitationRepository invitationRepository;
    private final EventInvitationMapper invitationMapper;

    // ============================================================
    // PRIVATE HELPER
    // ============================================================

    private Event getEventEntity(Long eventId) {

        return eventRepository.findByIdAndDeletedFalse(eventId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Event", eventId));
    }

    private EventInvitation getInvitationEntity(Long eventId, Long invitationId) {

        return invitationRepository.findByEventIdAndIdAndDeletedFalse(eventId, invitationId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Invitation", invitationId));
    }

    // ============================================================
    // INVITATION CRUD
    // ============================================================

    @Override
    public InvitationResponse createInvitation(Long eventId, CreateInvitationRequest request) {

        Event event = getEventEntity(eventId);

        if (invitationRepository.existsByEventIdAndParticipantEmailAndDeletedFalse(
                eventId, request.getParticipantEmail())) {
            throw DuplicateResourceException.forField("Invitation", "participantEmail", request.getParticipantEmail());
        }

        EventInvitation invitation = invitationMapper.toEntity(request);
        invitation.setEvent(event);

        invitation = invitationRepository.save(invitation);

        return invitationMapper.toResponse(invitation);
    }

    @Override
    public InvitationResponse updateInvitation(Long eventId, Long invitationId, UpdateInvitationRequest request) {

        getEventEntity(eventId);

        EventInvitation invitation = getInvitationEntity(eventId, invitationId);

        if (request.getParticipantEmail() != null
                && !request.getParticipantEmail().equals(invitation.getParticipantEmail())
                && invitationRepository.existsByEventIdAndParticipantEmailAndDeletedFalse(
                        eventId, request.getParticipantEmail())) {

            throw DuplicateResourceException.forField("Invitation", "participantEmail", request.getParticipantEmail());
        }

        invitationMapper.updateEntity(request, invitation);

        invitation = invitationRepository.save(invitation);

        return invitationMapper.toResponse(invitation);
    }

    @Override
    @Transactional(readOnly = true)
    public InvitationResponse getInvitation(Long eventId, Long invitationId) {

        getEventEntity(eventId);

        return invitationMapper.toResponse(getInvitationEntity(eventId, invitationId));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<InvitationResponse> getAllInvitations(Long eventId, InvitationStatus invitationStatus, Pageable pageable) {

        getEventEntity(eventId);

        Page<EventInvitation> page = invitationStatus != null
                ? invitationRepository.findByEventIdAndInvitationStatusAndDeletedFalse(eventId, invitationStatus, pageable)
                : invitationRepository.findByEventIdAndDeletedFalse(eventId, pageable);

        return PageResponse.from(page.map(invitationMapper::toResponse));
    }

    @Override
    public void deleteInvitation(Long eventId, Long invitationId) {

        getEventEntity(eventId);

        EventInvitation invitation = getInvitationEntity(eventId, invitationId);

        invitation.setDeleted(true);

        invitationRepository.save(invitation);
    }
}
