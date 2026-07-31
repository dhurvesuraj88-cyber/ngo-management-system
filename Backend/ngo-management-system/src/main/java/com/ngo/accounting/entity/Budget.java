package com.ngo.accounting.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ngo.accounting.enums.BudgetStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(
    name = "account_budgets_master",
    indexes = {
        @Index(name = "idx_budget_year", columnList = "fiscal_year"),
        @Index(name = "idx_budget_status", columnList = "status")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "budget_id")
    private Long budgetId;

    @NotBlank(message = "Fiscal year is required")
    @Column(name = "fiscal_year", nullable = false, length = 20)
    private String fiscalYear;

    @NotBlank(message = "Budget title is required")
    @Column(name = "budget_title", nullable = false, length = 150)
    private String budgetTitle;

    @Column(name = "project_name", length = 150)
    private String projectName;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "chart_of_account_id")
    private ChartOfAccount chartOfAccount;

    @NotNull(message = "Allocated amount is required")
    @Column(name = "allocated_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal allocatedAmount;

    @Builder.Default
    @Column(name = "utilized_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal utilizedAmount = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "remaining_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal remainingAmount = BigDecimal.ZERO;

    @NotNull(message = "Start date is required")
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private BudgetStatus status;

    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @Column(name = "updated_date", nullable = false)
    private LocalDateTime updatedDate;

    @PrePersist
    public void onCreate() {
        this.createdDate = LocalDateTime.now();
        this.updatedDate = LocalDateTime.now();
        if (this.utilizedAmount == null) this.utilizedAmount = BigDecimal.ZERO;
        if (this.remainingAmount == null) {
            this.remainingAmount = this.allocatedAmount.subtract(this.utilizedAmount);
        }
        if (this.status == null) this.status = BudgetStatus.APPROVED;
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedDate = LocalDateTime.now();
        if (this.allocatedAmount != null && this.utilizedAmount != null) {
            this.remainingAmount = this.allocatedAmount.subtract(this.utilizedAmount);
            if (this.utilizedAmount.compareTo(this.allocatedAmount) > 0) {
                this.status = BudgetStatus.OVER_BUDGET;
            }
        }
    }
}
