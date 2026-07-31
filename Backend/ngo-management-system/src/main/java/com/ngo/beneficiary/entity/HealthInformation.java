package com.ngo.beneficiary.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "health_information")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HealthInformation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "health_id")
    private Long healthId;

    @Column(name = "beneficiary_id", nullable = false)
    private Long beneficiaryId;

    @Column(name = "blood_group")
    private String bloodGroup;

    @Column(name = "height_cm")
    private Double heightCm;

    @Column(name = "weight_kg")
    private Double weightKg;

    @Column(name = "has_disability")
    private Boolean hasDisability;

    @Column(name = "disability_type")
    private String disabilityType;

    @Column(name = "chronic_illness")
    private String chronicIllness;

    @Column(name = "current_medications")
    private String currentMedications;

    @Column(name = "doctor_name")
    private String doctorName;

    @Column(name = "last_checkup_date")
    private LocalDate lastCheckupDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "health_status")
    private HealthStatus healthStatus;

    @Column(name = "remarks")
    private String remarks;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();

        if (hasDisability == null) {
            hasDisability = false;
        }

        if (healthStatus == null) {
            healthStatus = HealthStatus.GOOD;
        }
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
