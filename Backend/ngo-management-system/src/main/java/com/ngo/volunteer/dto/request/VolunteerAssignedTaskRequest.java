package com.ngo.volunteer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerAssignedTaskRequest {

    private Long volunteerId;

    private String taskTitle;

    private String taskDescription;

    private LocalDate assignedDate;

    private LocalDate dueDate;

    private String taskStatus;

    private String priority;

    private Long assignedBy;

    private String remarks;

}