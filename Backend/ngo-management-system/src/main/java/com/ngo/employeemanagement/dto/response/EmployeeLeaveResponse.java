package com.ngo.employeemanagement.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeLeaveResponse {

    private Long leaveId;

    private Long employeeId;

    private String leaveType;

    private LocalDate startDate;

    private LocalDate endDate;

    private Integer totalDays;

    private String leaveStatus;

    private String reason;

    private String approvedBy;

    private LocalDate approvalDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}