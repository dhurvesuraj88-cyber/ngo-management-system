package com.ngo.volunteer.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerAttendanceResponse {

    private Long attendanceId;

    private Long volunteerId;

    private LocalDate attendanceDate;

    private LocalTime checkIn;

    private LocalTime checkOut;

    private BigDecimal workingHours;

    private String attendanceStatus;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}