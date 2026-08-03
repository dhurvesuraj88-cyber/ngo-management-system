package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "projects_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String leader;
    private String location;
    private Double budget;
    private Double spent;
    private Integer beneficiariesTarget;
    private Integer beneficiariesReached;
    private String status; // In Progress, Planning, Completed, On Hold
    private LocalDate startDate;
    private LocalDate endDate;

    // New Requested Fields
    private String projectReportSummary; // Detailed status report summary
    private String projectReportUrl; // Downloadable Project Report PDF URL
    private LocalDate reportDate; // Last audit/report filing date
    private Integer progressPercentage; // Progress completion percentage (0 - 100%)
    private String progressMilestones; // Phase milestone tracking log
}
