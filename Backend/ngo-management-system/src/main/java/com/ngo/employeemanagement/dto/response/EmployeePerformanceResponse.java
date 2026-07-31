package com.ngo.employeemanagement.dto.response;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeePerformanceResponse {

    private Long performanceId;

    private Long employeeId;

    private LocalDate reviewDate;

    private Double communicationRating;

    private Double teamworkRating;

    private Double productivityRating;

    private Double overallRating;

    private String performanceStatus;

    private String feedback;

    private String reviewedBy;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}