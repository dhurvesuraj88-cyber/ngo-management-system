package com.ngo.compliance.dto;

import com.ngo.compliance.entity.enums.ActiveStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplianceTypeMasterDto {
    private Long complianceTypeId;

    @NotBlank(message = "compliance code is required")
    private String complianceCode;

    @NotBlank(message = "compliance name is required")
    private String complianceName;

    @NotBlank(message = "compliance category is required")
    private String complianceCategory;

    private String description;
    private Boolean mandatoryFlag;
    private ActiveStatus status;
    private String createdBy;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}
