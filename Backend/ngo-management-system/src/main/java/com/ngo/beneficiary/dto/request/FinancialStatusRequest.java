package com.ngo.beneficiary.dto.request;

import java.math.BigDecimal;

import com.ngo.beneficiary.entity.EmploymentStatus;
import com.ngo.beneficiary.entity.PovertyLevel;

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
public class FinancialStatusRequest {

    @NotNull(message = "Beneficiary ID is required")
    private Long beneficiaryId;

    private BigDecimal monthlyIncome;

    private String incomeSource;

    private EmploymentStatus employmentStatus;

    private Boolean bankAccountAvailable;

    private String bankName;

    private String accountNumber;

    private String ifscCode;

    private String governmentSchemeBenefits;

    private PovertyLevel povertyLevel;

    private String remarks;
}
