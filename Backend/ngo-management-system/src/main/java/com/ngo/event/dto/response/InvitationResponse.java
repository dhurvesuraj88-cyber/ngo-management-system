package com.ngo.event.dto.response;

import com.ngo.event.entity.enums.InvitationStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvitationResponse {

    private Long id;

    private Long eventId;

    private String participantName;

    private String participantEmail;

    private String participantPhone;

    private InvitationStatus invitationStatus;

    private LocalDate invitationDate;

    private LocalDate responseDate;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
