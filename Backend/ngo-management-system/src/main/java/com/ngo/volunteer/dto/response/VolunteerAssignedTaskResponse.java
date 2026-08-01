package com.ngo.volunteer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerAssignedTaskResponse {

    private Long taskId;

    private Long volunteerId;

    private String taskTitle;

    private String taskDescription;

    private LocalDate assignedDate;

    private LocalDate dueDate;

    private String taskStatus;

    private String priority;

    private Long assignedBy;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}