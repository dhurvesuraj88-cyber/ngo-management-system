package com.ngo.event.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ngo.event.entity.enums.Gender;
import com.ngo.event.entity.enums.RegistrationStatus;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

/**
 * A participant's registration for an {@link Event}. Owning ("many")
 * side of a many-to-one relationship back to {@code Event} via the
 * {@code event_id} foreign key on {@code event_registration}, and the
 * inverse ("one") side of a one-to-one relationship to
 * {@link EventAttendance}, since a registration has at most one
 * attendance record.
 *
 * <p>A unique constraint on ({@code event_id}, {@code email}) prevents
 * the same participant from registering twice for the same event.</p>
 */
@Getter
@Setter
@ToString(exclude = {"event", "attendance"})
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "event_registration",
        uniqueConstraints = @UniqueConstraint(name = "uk_registration_event_email", columnNames = {"event_id", "email"}),
        indexes = {
                @Index(name = "idx_registration_event", columnList = "event_id"),
                @Index(name = "idx_registration_status", columnList = "registration_status")
        })
@JsonIgnoreProperties({"attendance"})
public class EventRegistration extends BaseEntity {

    @Column(name = "participant_name", nullable = false, length = 150)
    private String participantName;

    @Column(name = "email", nullable = false, length = 150)
    private String email;

    @Column(name = "phone", length = 15)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", length = 20)
    private Gender gender;

    @Column(name = "age")
    private Integer age;

    @Column(name = "organization", length = 255)
    private String organization;

    @Column(name = "registration_date")
    private LocalDate registrationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "registration_status", nullable = false, length = 20)
    @Builder.Default
    private RegistrationStatus registrationStatus = RegistrationStatus.REGISTERED;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @OneToOne(mappedBy = "registration", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private EventAttendance attendance;
}
