package com.ngo.compliance.dto;

import com.ngo.compliance.entity.enums.AuditStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditReportMasterDto {
    private Long auditId;

    @NotNull(message = "compliance id is required")
    private Long complianceId;

    @NotBlank(message = "financial year is required")
    private String financialYear;

    private String auditorName;
    private String auditorRegistrationNo;
    private LocalDate auditStartDate;
    private LocalDate auditEndDate;
    private AuditStatus auditStatus;
    private String auditFindings;
    private String recommendation;
    private String reportFile;
}
