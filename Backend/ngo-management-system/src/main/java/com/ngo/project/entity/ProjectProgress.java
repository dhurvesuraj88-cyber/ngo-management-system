package com.ngo.project.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "project_progress_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "progress_id")
    private Long progressId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private ProjectMaster project;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "milestone_id", nullable = false)
    private ProjectMilestone milestone;

    @Column(name = "update_date")
    private LocalDate updateDate;

    @Column(name = "progress_percentage", precision = 5, scale = 2)
    private BigDecimal progressPercentage;

    @Column(name = "work_completed", columnDefinition = "TEXT")
    private String workCompleted;

    @Column(name = "issues", columnDefinition = "TEXT")
    private String issues;

    @Column(name = "updated_by")
    private Long updatedBy;

    @Column(name = "created_date", updatable = false)
    private LocalDateTime createdDate;

    @PrePersist
    public void prePersist() {

        createdDate = LocalDateTime.now();

        if (updateDate == null) {
            updateDate = LocalDate.now();
        }

        if (progressPercentage == null) {
            progressPercentage = BigDecimal.ZERO;
        }
    }

}