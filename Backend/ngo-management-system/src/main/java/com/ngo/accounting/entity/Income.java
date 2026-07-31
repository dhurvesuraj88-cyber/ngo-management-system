package com.ngo.accounting.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ngo.accounting.enums.IncomeStatus;
import com.ngo.accounting.enums.IncomeType;
import com.ngo.accounting.enums.PaymentMode;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(
    name = "account_income_master",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_income_no", columnNames = "income_number")
    },
    indexes = {
        @Index(name = "idx_income_type", columnList = "income_type"),
        @Index(name = "idx_income_date", columnList = "income_date"),
        @Index(name = "idx_income_status", columnList = "status")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Income {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "income_id")
    private Long incomeId;

    @NotBlank(message = "Income number is required")
    @Column(name = "income_number", nullable = false, length = 50)
    private String incomeNumber;

    @NotBlank(message = "Source / Donor name is required")
    @Column(name = "source_name", nullable = false, length = 150)
    private String sourceName;

    @NotNull(message = "Income type is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "income_type", nullable = false, length = 30)
    private IncomeType incomeType;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "chart_of_account_id")
    private ChartOfAccount chartOfAccount;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "bank_account_id")
    private BankAccount bankAccount;

    @NotNull(message = "Amount is required")
    @Column(name = "amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @NotNull(message = "Income date is required")
    @Column(name = "income_date", nullable = false)
    private LocalDate incomeDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_mode", length = 30)
    private PaymentMode paymentMode;

    @Column(name = "reference_number", length = 100)
    private String referenceNumber;

    @Column(name = "donor_pan_tax_id", length = 50)
    private String donorPanTaxId;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20)
    private IncomeStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "voucher_id")
    private Voucher voucher;

    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @Column(name = "updated_date", nullable = false)
    private LocalDateTime updatedDate;

    @PrePersist
    public void onCreate() {
        this.createdDate = LocalDateTime.now();
        this.updatedDate = LocalDateTime.now();
        if (this.status == null) this.status = IncomeStatus.RECEIVED;
        if (this.incomeDate == null) this.incomeDate = LocalDate.now();
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedDate = LocalDateTime.now();
    }
}
