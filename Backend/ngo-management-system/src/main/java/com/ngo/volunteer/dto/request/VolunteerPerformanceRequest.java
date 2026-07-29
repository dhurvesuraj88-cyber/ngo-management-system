package com.ngo.volunteer.dto.request;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerPerformanceRequest {

    private Long volunteerId;

    private LocalDate evaluationDate;

    private Double rating;

    private Integer completedTasks;

    private Double attendancePercentage;

    private String feedback;

    private Long evaluatedBy;

    private String remarks;

}