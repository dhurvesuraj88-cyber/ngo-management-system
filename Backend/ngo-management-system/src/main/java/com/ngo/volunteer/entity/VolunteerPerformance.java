package com.ngo.volunteer.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "volunteer_performance")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerPerformance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long performanceId;

    @Column(nullable = false)
    private Long volunteerId;

    private LocalDate evaluationDate;

    private Double rating;

    private Integer completedTasks;

    private Double attendancePercentage;

    @Column(columnDefinition = "TEXT")
    private String feedback;

    private Long evaluatedBy;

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