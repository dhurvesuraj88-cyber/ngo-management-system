package com.ngo.volunteer.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "volunteer_certificates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerCertificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long certificateId;

    // Foreign Key -> Volunteer Registration
    @Column(nullable = false)
    private Long volunteerId;

    @Column(nullable = false, length = 200)
    private String certificateName;

    @Column(length = 100)
    private String certificateType;
    // Training, Appreciation, Participation, Achievement

    @Column(length = 200)
    private String issuingOrganization;

    private LocalDate issueDate;

    private LocalDate expiryDate;

    @Column(length = 100)
    private String certificateNumber;

    @Column(length = 500)
    private String certificateFile;
    // File path or URL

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