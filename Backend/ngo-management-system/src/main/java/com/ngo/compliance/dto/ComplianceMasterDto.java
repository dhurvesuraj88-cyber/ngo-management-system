package com.ngo.compliance.dto;

import com.ngo.compliance.entity.enums.ComplianceStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplianceMasterDto {
    private Long complianceId;

    @NotNull(message = "compliance type id is required")
    private Long complianceTypeId;
    private String complianceTypeName;

    @NotBlank(message = "document name is required")
    private String documentName;

    private String documentNumber;
    private String issuingAuthority;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private Boolean renewalRequired;
    private String renewalFrequency;
    private String fileName;
    private String filePath;
    private String fileType;
    private Long fileSize;
    private ComplianceStatus complianceStatus;
    private String remarks;
    private String approvedBy;
    private LocalDate approvalDate;
    private String createdBy;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}
