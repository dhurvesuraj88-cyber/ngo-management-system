package com.ngo.compliance.dto;

import com.ngo.compliance.entity.enums.ApprovalStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplianceApprovalHistoryDto {
    private Long approvalId;

    @NotNull(message = "compliance id is required")
    private Long complianceId;

    @NotBlank(message = "action is required")
    private String action;

    private String approvedBy;
    private ApprovalStatus approvalStatus;
    private String comments;
    private LocalDateTime approvalDate;
}
