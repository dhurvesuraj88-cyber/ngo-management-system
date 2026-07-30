package com.ngo.compliance.entity;

import com.ngo.compliance.entity.enums.AnnualReportStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "compliance_annual_report_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnnualReportMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "annual_report_id")
    private Long annualReportId;

    @Column(name = "financial_year", nullable = false, length = 20)
    private String financialYear;

    @Column(name = "report_title", nullable = false, length = 255)
    private String reportTitle;

    @Column(name = "published_date")
    private LocalDate publishedDate;

    @Column(name = "prepared_by", length = 100)
    private String preparedBy;

    @Column(name = "approved_by", length = 100)
    private String approvedBy;

    @Column(name = "report_file_path", length = 500)
    private String reportFilePath;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    @Builder.Default
    private AnnualReportStatus status = AnnualReportStatus.DRAFT;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;
}
