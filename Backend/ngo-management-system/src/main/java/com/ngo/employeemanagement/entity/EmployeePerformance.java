package com.ngo.employeemanagement.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "employee_performance")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeePerformance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long performanceId;

    private Long employeeId;

    private LocalDate reviewDate;

    private Double communicationRating;

    private Double teamworkRating;

    private Double productivityRating;

    private Double overallRating;

    @Enumerated(EnumType.STRING)
    private PerformanceStatus performanceStatus;

    @Column(length = 1000)
    private String feedback;

    private String reviewedBy;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();

        if (performanceStatus == null) {
            performanceStatus = PerformanceStatus.PENDING;
        }
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}