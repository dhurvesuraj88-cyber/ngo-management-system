package com.ngo.event.dto.request;

import com.ngo.event.entity.enums.AttendanceStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateAttendanceRequest {

    private LocalDateTime checkInTime;

    private LocalDateTime checkOutTime;

    private AttendanceStatus attendanceStatus;

    private String remarks;
}
