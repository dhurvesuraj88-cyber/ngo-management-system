package com.ngo.beneficiary.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ngo.beneficiary.entity.HealthStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HealthInformationResponse {

    private Long healthId;

    private Long beneficiaryId;

    private String bloodGroup;

    private Double heightCm;

    private Double weightKg;

    private Boolean hasDisability;

    private String disabilityType;

    private String chronicIllness;

    private String currentMedications;

    private String doctorName;

    private LocalDate lastCheckupDate;

    private HealthStatus healthStatus;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
