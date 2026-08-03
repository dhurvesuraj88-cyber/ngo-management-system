package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "reports_analytics_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reportTitle; // e.g. Annual Financial Audit Report FY 2025-26
    private String reportType; // MIS Dashboard, Donation Reports, Donor Reports, Beneficiary Reports, Volunteer Reports, Financial Reports, Campaign Reports, Project Reports, CSR Reports, FCRA Reports
    private String fiscalYear; // FY 2025-26, FY 2024-25, Q1 2026
    private LocalDate generatedDate; // Filing / Generation Date
    private String generatedBy; // System Admin, Statutory Auditor, Director
    private String fileFormat; // PDF, Excel (.xlsx), CSV
    private String fileSize; // e.g. 2.4 MB, 850 KB
    private String reportUrl; // Downloadable Report Document PDF/Excel URL
    private String summaryNotes; // Executive summary & audit findings
    private String status; // Published, Approved, Draft, Archived
}
