package com.ngo.dashboard.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ngo.dashboard.enums.VolunteerStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "dashboard_volunteer_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VolunteerMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "volunteer_id")
    private Long volunteerId;

    @NotBlank
    @Column(name = "volunteer_code", nullable = false, unique = true, length = 30)
    private String volunteerCode;

    @NotBlank
    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;

    @Email
    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "mobile", length = 15)
    private String mobile;

    @Column(name = "joining_date")
    private LocalDate joiningDate;

    @Column(name = "skills", length = 250)
    private String skills;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private VolunteerStatus status = VolunteerStatus.ACTIVE;

    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @PrePersist
    public void prePersist() {
        if (createdDate == null) {
            createdDate = LocalDateTime.now();
        }

        if (status == null) {
            status = VolunteerStatus.ACTIVE;
        }
    }
}