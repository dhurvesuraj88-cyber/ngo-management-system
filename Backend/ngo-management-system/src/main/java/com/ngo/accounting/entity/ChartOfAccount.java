package com.ngo.accounting.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.ngo.accounting.enums.AccountCategory;
import com.ngo.accounting.enums.AccountType;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(
    name = "account_chart_of_acc_master",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_acc_code", columnNames = "account_code")
    },
    indexes = {
        @Index(name = "idx_acc_type", columnList = "account_type"),
        @Index(name = "idx_acc_category", columnList = "category")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChartOfAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "account_id")
    private Long accountId;

    @NotBlank(message = "Account code is required")
    @Column(name = "account_code", nullable = false, length = 50)
    private String accountCode;

    @NotBlank(message = "Account name is required")
    @Column(name = "account_name", nullable = false, length = 150)
    private String accountName;

    @NotNull(message = "Account type is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", nullable = false, length = 30)
    private AccountType accountType;

    @NotNull(message = "Account category is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 40)
    private AccountCategory category;

    @Builder.Default
    @Column(name = "opening_balance", nullable = false, precision = 15, scale = 2)
    private BigDecimal openingBalance = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "current_balance", nullable = false, precision = 15, scale = 2)
    private BigDecimal currentBalance = BigDecimal.ZERO;

    @Column(name = "description", length = 500)
    private String description;

    @Builder.Default
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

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
        if (this.isActive == null) this.isActive = true;
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedDate = LocalDateTime.now();
    }
}
