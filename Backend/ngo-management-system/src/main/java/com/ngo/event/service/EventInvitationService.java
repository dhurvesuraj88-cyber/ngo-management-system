package com.ngo.event.service;

import com.ngo.event.common.PageResponse;
import com.ngo.event.dto.request.CreateInvitationRequest;
import com.ngo.event.dto.request.UpdateInvitationRequest;
import com.ngo.event.dto.response.InvitationResponse;
import com.ngo.event.entity.enums.InvitationStatus;
import org.springframework.data.domain.Pageable;

public interface EventInvitationService {

    InvitationResponse createInvitation(Long eventId, CreateInvitationRequest request);

    InvitationResponse updateInvitation(Long eventId, Long invitationId, UpdateInvitationRequest request);

    InvitationResponse getInvitation(Long eventId, Long invitationId);

    PageResponse<InvitationResponse> getAllInvitations(Long eventId, InvitationStatus invitationStatus, Pageable pageable);

    void deleteInvitation(Long eventId, Long invitationId);
}
