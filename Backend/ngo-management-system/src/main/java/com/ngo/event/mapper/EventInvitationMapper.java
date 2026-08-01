package com.ngo.event.mapper;

import com.ngo.event.dto.request.CreateInvitationRequest;
import com.ngo.event.dto.request.UpdateInvitationRequest;
import com.ngo.event.dto.response.InvitationResponse;
import com.ngo.event.entity.EventInvitation;
import com.ngo.event.entity.enums.InvitationStatus;
import org.springframework.stereotype.Component;

@Component
public class EventInvitationMapper {

    public EventInvitation toEntity(CreateInvitationRequest request) {

        if (request == null) {
            return null;
        }

        return EventInvitation.builder()
                .participantName(request.getParticipantName())
                .participantEmail(request.getParticipantEmail())
                .participantPhone(request.getParticipantPhone())
                .invitationStatus(request.getInvitationStatus() != null
                        ? request.getInvitationStatus() : InvitationStatus.PENDING)
                .invitationDate(request.getInvitationDate())
                .responseDate(request.getResponseDate())
                .remarks(request.getRemarks())
                .build();
    }

    public void updateEntity(UpdateInvitationRequest request, EventInvitation entity) {

        if (request == null || entity == null) {
            return;
        }

        if (request.getParticipantName() != null) {
            entity.setParticipantName(request.getParticipantName());
        }
        if (request.getParticipantEmail() != null) {
            entity.setParticipantEmail(request.getParticipantEmail());
        }
        if (request.getParticipantPhone() != null) {
            entity.setParticipantPhone(request.getParticipantPhone());
        }
        if (request.getInvitationStatus() != null) {
            entity.setInvitationStatus(request.getInvitationStatus());
        }
        if (request.getInvitationDate() != null) {
            entity.setInvitationDate(request.getInvitationDate());
        }
        if (request.getResponseDate() != null) {
            entity.setResponseDate(request.getResponseDate());
        }
        if (request.getRemarks() != null) {
            entity.setRemarks(request.getRemarks());
        }
    }

    public InvitationResponse toResponse(EventInvitation entity) {

        if (entity == null) {
            return null;
        }

        return InvitationResponse.builder()
                .id(entity.getId())
                .eventId(entity.getEvent() != null ? entity.getEvent().getId() : null)
                .participantName(entity.getParticipantName())
                .participantEmail(entity.getParticipantEmail())
                .participantPhone(entity.getParticipantPhone())
                .invitationStatus(entity.getInvitationStatus())
                .invitationDate(entity.getInvitationDate())
                .responseDate(entity.getResponseDate())
                .remarks(entity.getRemarks())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
