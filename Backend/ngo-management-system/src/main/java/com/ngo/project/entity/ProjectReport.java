package com.ngo.project.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;


import com.ngo.project.enums.ReportStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "project_report_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "report_id")
    private Long reportId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private ProjectMaster project;

    @Column(name = "report_title", nullable = false, length = 200)
    private String reportTitle;

    @Column(name = "report_type", length = 100)
    private String reportType;

    @Column(name = "report_from_date")
    private LocalDate reportFromDate;

    @Column(name = "report_to_date")
    private LocalDate reportToDate;

    @Column(name = "generated_by")
    private Long generatedBy;

    @Column(name = "generated_date")
    private LocalDateTime generatedDate;

    @Column(name = "file_path", length = 500)
    private String filePath;

    @Column(columnDefinition = "TEXT")
    private String remarks;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private ReportStatus status;

    @Column(name = "created_date", updatable = false)
    private LocalDateTime createdDate;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;

    @PrePersist
    public void prePersist() {
        createdDate = LocalDateTime.now();
        generatedDate = LocalDateTime.now();
        status = ReportStatus.ACTIVE;
    }

    @PreUpdate
    public void preUpdate() {
        updatedDate = LocalDateTime.now();
    }
}