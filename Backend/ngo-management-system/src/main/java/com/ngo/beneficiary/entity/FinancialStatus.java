package com.ngo.beneficiary.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "financial_status")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FinancialStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "financial_id")
    private Long financialId;

    @Column(name = "beneficiary_id", nullable = false)
    private Long beneficiaryId;

    @Column(name = "monthly_income")
    private BigDecimal monthlyIncome;

    @Column(name = "income_source")
    private String incomeSource;

    @Enumerated(EnumType.STRING)
    @Column(name = "employment_status")
    private EmploymentStatus employmentStatus;

    @Column(name = "bank_account_available")
    private Boolean bankAccountAvailable;

    @Column(name = "bank_name")
    private String bankName;

    @Column(name = "account_number")
    private String accountNumber;

    @Column(name = "ifsc_code")
    private String ifscCode;

    @Column(name = "government_scheme_benefits")
    private String governmentSchemeBenefits;

    @Enumerated(EnumType.STRING)
    @Column(name = "poverty_level")
    private PovertyLevel povertyLevel;

    @Column(name = "remarks")
    private String remarks;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();

        if (employmentStatus == null) {
            employmentStatus = EmploymentStatus.UNEMPLOYED;
        }

        if (bankAccountAvailable == null) {
            bankAccountAvailable = false;
        }
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
