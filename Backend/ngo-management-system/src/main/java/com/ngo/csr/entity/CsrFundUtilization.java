package com.ngo.csr.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "csr_fund_utilization_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CsrFundUtilization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "utilization_id")
    private Long utilizationId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "csr_project_id")
    private CsrProject csrProject;

    @Column(name = "expense_id")
    private Long expenseId;

    @Column(name = "utilization_date")
    private LocalDate utilizationDate;

    @Column(name = "expense_category", length = 100)
    private String expenseCategory;

    @Column(name = "utilized_amount", precision = 15, scale = 2)
    private BigDecimal utilizedAmount;

    @Column(name = "utilization_percentage", precision = 5, scale = 2)
    private BigDecimal utilizationPercentage;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "approved_by")
    private Long approvedBy;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        if (utilizationDate == null) {
            utilizationDate = LocalDate.now();
        }
    }
}
