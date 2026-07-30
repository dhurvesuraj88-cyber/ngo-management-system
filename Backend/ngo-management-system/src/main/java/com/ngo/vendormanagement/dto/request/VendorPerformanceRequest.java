package com.ngo.vendormanagement.dto.request;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VendorPerformanceRequest {

    private Long vendorId;

    private LocalDate evaluationDate;

    private Double qualityRating;

    private Double deliveryRating;

    private Double communicationRating;

    private Double overallRating;

    private String status;

    private String feedback;

    private String evaluatedBy;
}