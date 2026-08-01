package com.ngo.employeemanagement.dto.response;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeAttendanceResponse {

    private Long attendanceId;

    private Long employeeId;

    private LocalDate attendanceDate;

    private LocalTime checkInTime;

    private LocalTime checkOutTime;

    private Double workingHours;

    private String attendanceStatus;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}