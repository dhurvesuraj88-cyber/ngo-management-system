package com.ngo.vendormanagement.dto.response;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VendorPerformanceResponse {

    private Long performanceId;

    private Long vendorId;

    private LocalDate evaluationDate;

    private Double qualityRating;

    private Double deliveryRating;

    private Double communicationRating;

    private Double overallRating;

    private String status;

    private String feedback;

    private String evaluatedBy;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}