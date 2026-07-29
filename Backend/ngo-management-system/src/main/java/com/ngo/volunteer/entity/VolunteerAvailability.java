package com.ngo.volunteer.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "volunteer_availability")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerAvailability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long availabilityId;

    @Column(nullable = false)
    private Long volunteerId;

    @Column(length = 20)
    private String dayOfWeek;
    // MONDAY, TUESDAY, ...

    private LocalTime availableFrom;

    private LocalTime availableTo;

    @Column(length = 20)
    private String availabilityStatus;
    // AVAILABLE, NOT_AVAILABLE

    @Column(columnDefinition = "TEXT")
    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}