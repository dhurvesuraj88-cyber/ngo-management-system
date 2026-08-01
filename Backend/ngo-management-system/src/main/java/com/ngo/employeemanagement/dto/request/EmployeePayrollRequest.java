package com.ngo.employeemanagement.dto.request;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeePayrollRequest {

    private Long employeeId;
    private String payrollNumber;
    private String payPeriod;
    private LocalDate paymentDate;
    private BigDecimal basicSalary;
    private BigDecimal allowances;
    private BigDecimal deductions;
    private String payrollStatus;
    private String remarks;
}