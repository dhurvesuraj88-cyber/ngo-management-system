package com.ngo.event.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ngo.event.entity.enums.AttendanceStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

/**
 * Attendance record for a single {@link EventRegistration}. Owning side
 * of a one-to-one relationship back to {@code EventRegistration} via the
 * unique {@code registration_id} foreign key on {@code event_attendance}
 * — a registration has at most one attendance record, mirroring the
 * one-to-one profile-section pattern used by the NGO Profile module
 * (e.g. {@code Ngo}/{@code NgoRegistration}).
 */
@Getter
@Setter
@ToString(exclude = "registration")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "event_attendance",
        indexes = {
                @Index(name = "idx_attendance_status", columnList = "attendance_status")
        })
public class EventAttendance extends BaseEntity {

    @Column(name = "check_in_time")
    private LocalDateTime checkInTime;

    @Column(name = "check_out_time")
    private LocalDateTime checkOutTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "attendance_status", nullable = false, length = 20)
    @Builder.Default
    private AttendanceStatus attendanceStatus = AttendanceStatus.ABSENT;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "registration_id", nullable = false, unique = true)
    private EventRegistration registration;
}
