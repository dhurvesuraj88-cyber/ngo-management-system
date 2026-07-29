package com.ngo.volunteer.dto.request;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerAttendanceRequest {

    private Long volunteerId;

    private LocalDate attendanceDate;

    private LocalTime checkIn;

    private LocalTime checkOut;

    private BigDecimal workingHours;

    private String attendanceStatus;

    private String remarks;

}