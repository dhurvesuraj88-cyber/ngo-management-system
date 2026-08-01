package com.ngo.employeemanagement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "employee_payroll")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeePayroll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long payrollId;

    private Long employeeId;

    @Column(nullable = false, unique = true)
    private String payrollNumber;

    private String payPeriod;

    private LocalDate paymentDate;

    private BigDecimal basicSalary;

    private BigDecimal allowances;

    private BigDecimal deductions;

    private BigDecimal netSalary;

    @Enumerated(EnumType.STRING)
    private PayrollStatus payrollStatus;

    @Column(length = 500)
    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();

        if (payrollStatus == null) {
            payrollStatus = PayrollStatus.PENDING;
        }

        if (basicSalary != null) {
            BigDecimal allowance = allowances == null ? BigDecimal.ZERO : allowances;
            BigDecimal deduction = deductions == null ? BigDecimal.ZERO : deductions;
            netSalary = basicSalary.add(allowance).subtract(deduction);
        }
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();

        if (basicSalary != null) {
            BigDecimal allowance = allowances == null ? BigDecimal.ZERO : allowances;
            BigDecimal deduction = deductions == null ? BigDecimal.ZERO : deductions;
            netSalary = basicSalary.add(allowance).subtract(deduction);
        }
    }
}