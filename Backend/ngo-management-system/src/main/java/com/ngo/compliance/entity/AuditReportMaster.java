package com.ngo.compliance.entity;

import com.ngo.compliance.entity.enums.AuditStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "compliance_audit_report_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditReportMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "audit_id")
    private Long auditId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "compliance_id", nullable = false)
    private ComplianceMaster compliance;

    @Column(name = "financial_year", nullable = false, length = 20)
    private String financialYear;

    @Column(name = "auditor_name", length = 150)
    private String auditorName;

    @Column(name = "auditor_registration_no", length = 100)
    private String auditorRegistrationNo;

    @Column(name = "audit_start_date")
    private LocalDate auditStartDate;

    @Column(name = "audit_end_date")
    private LocalDate auditEndDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "audit_status", nullable = false)
    @Builder.Default
    private AuditStatus auditStatus = AuditStatus.PENDING;

    @Column(name = "audit_findings", columnDefinition = "TEXT")
    private String auditFindings;

    @Column(name = "recommendation", columnDefinition = "TEXT")
    private String recommendation;

    @Column(name = "report_file", length = 500)
    private String reportFile;
}
