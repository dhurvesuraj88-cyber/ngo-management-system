package com.ngo.employeemanagement.dto.request;

import java.time.LocalDate;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeLeaveRequest {

    private Long employeeId;

    private String leaveType;

    private LocalDate startDate;

    private LocalDate endDate;

    private Integer totalDays;

    private String leaveStatus;

    private String reason;

    private String approvedBy;

    private LocalDate approvalDate;
}