package com.ngo.compliance.dto;

import com.ngo.compliance.entity.enums.AnnualReportStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnnualReportMasterDto {
    private Long annualReportId;

    @NotBlank(message = "financial year is required")
    private String financialYear;

    @NotBlank(message = "report title is required")
    private String reportTitle;

    private LocalDate publishedDate;
    private String preparedBy;
    private String approvedBy;
    private String reportFilePath;
    private AnnualReportStatus status;
    private String remarks;
}
