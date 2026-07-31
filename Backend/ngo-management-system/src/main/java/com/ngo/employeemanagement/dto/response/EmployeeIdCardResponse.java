package com.ngo.employeemanagement.dto.response;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeIdCardResponse {

    private Long idCardId;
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
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}