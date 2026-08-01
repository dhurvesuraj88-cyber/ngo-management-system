package com.ngo.volunteer.service;

import java.util.List;

import com.ngo.volunteer.dto.request.VolunteerAssignedTaskRequest;
import com.ngo.volunteer.dto.response.VolunteerAssignedTaskResponse;





public interface VolunteerAssignedTaskService {

    VolunteerAssignedTaskResponse createTask(
            VolunteerAssignedTaskRequest request);

    VolunteerAssignedTaskResponse getTaskById(
            Long taskId);

    List<VolunteerAssignedTaskResponse> getAllTasks();

    List<VolunteerAssignedTaskResponse> getTasksByVolunteerId(
            Long volunteerId);

    VolunteerAssignedTaskResponse updateTask(
            Long taskId,
            VolunteerAssignedTaskRequest request);

    void deleteTask(Long taskId);

}