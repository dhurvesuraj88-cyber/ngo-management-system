package com.ngo.compliance.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplianceActivityLogDto {
    private Long logId;
    private Long complianceId;
    private String actionType;
    private String performedBy;
    private LocalDateTime actionDate;
    private String description;
}
