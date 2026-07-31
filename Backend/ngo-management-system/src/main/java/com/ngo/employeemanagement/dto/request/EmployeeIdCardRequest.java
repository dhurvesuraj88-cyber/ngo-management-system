package com.ngo.employeemanagement.dto.request;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeIdCardRequest {

    private Long employeeId;
    private String cardNumber;
    private String employeeCode;
    private String employeeName;
    private String department;
    private String designation;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String status;
    private String remarks;
}