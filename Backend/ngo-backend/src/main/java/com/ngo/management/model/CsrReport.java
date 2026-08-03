package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "csr_reports_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CsrReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reportTitle;
    private String reportType; // Annual Impact Assessment, MCA CSR-1 Compliance, Financial Audit, Mid-Term Progress
    private String financialYear; // FY 2025-26, FY 2024-25
    private String corporatePartner;
    private LocalDate submissionDate;
    private String auditedBy;
    private String status; // Approved, Submitted, Under Review
}
