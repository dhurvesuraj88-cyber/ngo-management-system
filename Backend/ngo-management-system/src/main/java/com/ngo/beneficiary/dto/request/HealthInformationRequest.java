package com.ngo.beneficiary.dto.request;

import java.time.LocalDate;

import com.ngo.beneficiary.entity.HealthStatus;

import jakarta.validation.constraints.NotNull;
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
public class HealthInformationRequest {

    @NotNull(message = "Beneficiary ID is required")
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
}
