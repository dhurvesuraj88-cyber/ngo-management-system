package com.ngo.csr.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ngo.csr.entity.CsrProject;
import com.ngo.csr.enums.ApprovalStatus;
import com.ngo.csr.enums.ReportType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "csr_report_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CsrReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "report_id")
    private Long reportId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "csr_project_id")
    private CsrProject csrProject;

    @Enumerated(EnumType.STRING)
    @Column(name = "report_type")
    private ReportType reportType;

    @Column(name = "report_title", length = 200, nullable = false)
    private String reportTitle;

    @Column(name = "report_date")
    private LocalDate reportDate;

    @Column(name = "beneficiaries_served")
    private Integer beneficiariesServed;

    @Column(name = "total_fund_received", precision = 15, scale = 2)
    private BigDecimal totalFundReceived;

    @Column(name = "total_fund_utilized", precision = 15, scale = 2)
    private BigDecimal totalFundUtilized;

    @Column(name = "project_progress", columnDefinition = "TEXT")
    private String projectProgress;

    @Column(name = "achievements", columnDefinition = "TEXT")
    private String achievements;

    @Column(name = "challenges", columnDefinition = "TEXT")
    private String challenges;

    @Column(name = "recommendations", columnDefinition = "TEXT")
    private String recommendations;

    @Column(name = "report_file", length = 500)
    private String reportFile;

    @Column(name = "prepared_by")
    private Long preparedBy;

    @Column(name = "approved_by")
    private Long approvedBy;

    @Enumerated(EnumType.STRING)
    @Column(name = "approval_status")
    private ApprovalStatus approvalStatus;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        if (reportDate == null) {
            reportDate = LocalDate.now();
        }
        if (approvalStatus == null) {
            approvalStatus = ApprovalStatus.PENDING;
        }
    }
}
