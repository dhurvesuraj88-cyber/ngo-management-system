package com.ngo.event.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ngo.event.entity.enums.InvitationStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

/**
 * An invitation extended to a prospective participant for an
 * {@link Event}. Owning ("many") side of a many-to-one relationship
 * back to {@code Event} via the {@code event_id} foreign key on
 * {@code event_invitation}.
 */
@Getter
@Setter
@ToString(exclude = "event")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "event_invitation",
        indexes = {
                @Index(name = "idx_invitation_event", columnList = "event_id"),
                @Index(name = "idx_invitation_status", columnList = "invitation_status")
        })
public class EventInvitation extends BaseEntity {

    @Column(name = "participant_name", nullable = false, length = 150)
    private String participantName;

    @Column(name = "participant_email", nullable = false, length = 150)
    private String participantEmail;

    @Column(name = "participant_phone", length = 15)
    private String participantPhone;

    @Enumerated(EnumType.STRING)
    @Column(name = "invitation_status", nullable = false, length = 20)
    @Builder.Default
    private InvitationStatus invitationStatus = InvitationStatus.PENDING;

    @Column(name = "invitation_date")
    private LocalDate invitationDate;

    @Column(name = "response_date")
    private LocalDate responseDate;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;
}
