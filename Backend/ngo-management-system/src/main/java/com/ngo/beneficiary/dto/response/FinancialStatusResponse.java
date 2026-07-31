package com.ngo.beneficiary.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.ngo.beneficiary.entity.EmploymentStatus;
import com.ngo.beneficiary.entity.PovertyLevel;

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
public class FinancialStatusResponse {

    private Long financialId;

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

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
