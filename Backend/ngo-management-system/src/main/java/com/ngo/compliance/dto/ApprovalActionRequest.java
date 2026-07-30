package com.ngo.compliance.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApprovalActionRequest {

    @NotBlank(message = "approvedBy is required")
    private String approvedBy;

    private String comments;
}
