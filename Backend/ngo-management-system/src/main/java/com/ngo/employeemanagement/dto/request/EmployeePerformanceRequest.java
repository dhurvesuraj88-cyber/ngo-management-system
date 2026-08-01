package com.ngo.employeemanagement.dto.request;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeePerformanceRequest {

    private Long employeeId;

    private LocalDate reviewDate;

    private Double communicationRating;

    private Double teamworkRating;

    private Double productivityRating;

    private Double overallRating;

    private String performanceStatus;

    private String feedback;

    private String reviewedBy;
}