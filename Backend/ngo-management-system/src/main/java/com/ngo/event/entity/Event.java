package com.ngo.event.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ngo.event.entity.enums.EventStatus;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Aggregate root of the Event Management module. Represents a single
 * NGO event and owns — by composition — every record scoped to it:
 * invitations, registrations, feedback, and expenses. Attendance records
 * are owned one level down, by {@link EventRegistration}, since
 * attendance is tracked per registered participant rather than per event
 * directly.
 *
 * <p>All child records hold the foreign key back to this entity (or, for
 * attendance, back to the registration). Cascading and orphan removal
 * are enabled on every collection here so that removing an event
 * consistently removes everything scoped to it, since none of these
 * child records have any independent meaning outside their owning
 * event — the same composition pattern used by the NGO Profile module's
 * {@code Ngo} aggregate root.</p>
 */
@Getter
@Setter
@ToString(exclude = {"invitations", "registrations", "feedbackList", "expenses"})
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "event",
        indexes = {
                @Index(name = "idx_event_status", columnList = "event_status"),
                @Index(name = "idx_event_start_date", columnList = "start_date"),
                @Index(name = "idx_event_city", columnList = "city")
        })
@JsonIgnoreProperties({"invitations", "registrations", "feedbackList", "expenses"})
public class Event extends BaseEntity {

    @Column(name = "event_code", nullable = false, unique = true, length = 50)
    private String eventCode;

    @Column(name = "event_name", nullable = false, length = 255)
    private String eventName;

    @Column(name = "event_description", columnDefinition = "TEXT")
    private String eventDescription;

    @Column(name = "event_category", length = 100)
    private String eventCategory;

    @Column(name = "event_type", length = 100)
    private String eventType;

    @Column(name = "organizer_name", nullable = false, length = 150)
    private String organizerName;

    @Column(name = "organizer_email", nullable = false, length = 150)
    private String organizerEmail;

    @Column(name = "organizer_phone", length = 15)
    private String organizerPhone;

    @Column(name = "venue_name", length = 255)
    private String venueName;

    @Column(name = "venue_address", columnDefinition = "TEXT")
    private String venueAddress;

    @Column(name = "city", length = 100)
    private String city;

    @Column(name = "state", length = 100)
    private String state;

    @Column(name = "country", length = 100)
    private String country;

    @Column(name = "postal_code", length = 10)
    private String postalCode;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Column(name = "start_time")
    private LocalTime startTime;

    @Column(name = "end_time")
    private LocalTime endTime;

    @Column(name = "registration_deadline")
    private LocalDate registrationDeadline;

    @Column(name = "maximum_participants")
    private Integer maximumParticipants;

    @Enumerated(EnumType.STRING)
    @Column(name = "event_status", nullable = false, length = 20)
    @Builder.Default
    private EventStatus eventStatus = EventStatus.DRAFT;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    // ------------------------------------------------------------------
    // One-to-many collections (child owns the event_id foreign key)
    // ------------------------------------------------------------------

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<EventInvitation> invitations = new ArrayList<>();

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<EventRegistration> registrations = new ArrayList<>();

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<EventFeedback> feedbackList = new ArrayList<>();

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<EventExpense> expenses = new ArrayList<>();
}
