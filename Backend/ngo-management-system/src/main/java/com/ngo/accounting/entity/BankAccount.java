package com.ngo.accounting.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.ngo.accounting.enums.BankAccountType;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(
    name = "account_bank_acc_master",
    indexes = {
        @Index(name = "idx_bank_acc_type", columnList = "account_type")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bank_account_id")
    private Long bankAccountId;

    @NotBlank(message = "Account name is required")
    @Column(name = "account_name", nullable = false, length = 150)
    private String accountName;

    @NotBlank(message = "Account number is required")
    @Column(name = "account_number", nullable = false, length = 50)
    private String accountNumber;

    @Column(name = "bank_name", length = 100)
    private String bankName;

    @Column(name = "branch_name", length = 100)
    private String branchName;

    @Column(name = "ifsc_code", length = 20)
    private String ifscCode;

    @NotNull(message = "Bank account type is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", nullable = false, length = 30)
    private BankAccountType accountType;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "chart_of_account_id")
    private ChartOfAccount chartOfAccount;

    @Builder.Default
    @Column(name = "opening_balance", nullable = false, precision = 15, scale = 2)
    private BigDecimal openingBalance = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "current_balance", nullable = false, precision = 15, scale = 2)
    private BigDecimal currentBalance = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "status", nullable = false, length = 20)
    private String status = "ACTIVE";

    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @Column(name = "updated_date", nullable = false)
    private LocalDateTime updatedDate;

    @PrePersist
    public void onCreate() {
        this.createdDate = LocalDateTime.now();
        this.updatedDate = LocalDateTime.now();
        if (this.openingBalance == null) this.openingBalance = BigDecimal.ZERO;
        if (this.currentBalance == null) this.currentBalance = this.openingBalance;
        if (this.status == null) this.status = "ACTIVE";
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedDate = LocalDateTime.now();
    }
}
