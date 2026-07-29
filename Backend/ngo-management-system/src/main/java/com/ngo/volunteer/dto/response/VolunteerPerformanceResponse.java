package com.ngo.volunteer.dto.response;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerPerformanceResponse {

    private Long performanceId;

    private Long volunteerId;

    private LocalDate evaluationDate;

    private Double rating;

    private Integer completedTasks;

    private Double attendancePercentage;

    private String feedback;

    private Long evaluatedBy;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}