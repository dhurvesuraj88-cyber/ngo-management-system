package com.ngo.volunteer.serviceImpl;



import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.volunteer.dto.request.VolunteerAssignedTaskRequest;
import com.ngo.volunteer.dto.response.VolunteerAssignedTaskResponse;
import com.ngo.volunteer.entity.VolunteerAssignedTask;
import com.ngo.volunteer.repository.VolunteerAssignedTaskRepository;
import com.ngo.volunteer.service.VolunteerAssignedTaskService;

@Service
public class VolunteerAssignedTaskServiceImpl
        implements VolunteerAssignedTaskService {

    private final VolunteerAssignedTaskRepository repository;

    public VolunteerAssignedTaskServiceImpl(
            VolunteerAssignedTaskRepository repository) {

        this.repository = repository;
    }

    @Override
    public VolunteerAssignedTaskResponse createTask(
            VolunteerAssignedTaskRequest request) {

        VolunteerAssignedTask task =
                new VolunteerAssignedTask();

        task.setVolunteerId(request.getVolunteerId());
        task.setTaskTitle(request.getTaskTitle());
        task.setTaskDescription(request.getTaskDescription());
        task.setAssignedDate(request.getAssignedDate());
        task.setDueDate(request.getDueDate());
        task.setTaskStatus(request.getTaskStatus());
        task.setPriority(request.getPriority());
        task.setAssignedBy(request.getAssignedBy());
        task.setRemarks(request.getRemarks());

        VolunteerAssignedTask saved =
                repository.save(task);

        return mapToResponse(saved);
    }

    @Override
    public VolunteerAssignedTaskResponse getTaskById(
            Long taskId) {

        VolunteerAssignedTask task =
                repository.findById(taskId)
                .orElseThrow(() ->
                new RuntimeException(
                "Assigned Task Not Found"));

        return mapToResponse(task);
    }

    @Override
    public List<VolunteerAssignedTaskResponse> getAllTasks() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<VolunteerAssignedTaskResponse> getTasksByVolunteerId(
            Long volunteerId) {

        return repository.findByVolunteerId(volunteerId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VolunteerAssignedTaskResponse updateTask(
            Long taskId,
            VolunteerAssignedTaskRequest request) {

        VolunteerAssignedTask task =
                repository.findById(taskId)
                .orElseThrow(() ->
                new RuntimeException(
                "Assigned Task Not Found"));

        task.setVolunteerId(request.getVolunteerId());
        task.setTaskTitle(request.getTaskTitle());
        task.setTaskDescription(request.getTaskDescription());
        task.setAssignedDate(request.getAssignedDate());
        task.setDueDate(request.getDueDate());
        task.setTaskStatus(request.getTaskStatus());
        task.setPriority(request.getPriority());
        task.setAssignedBy(request.getAssignedBy());
        task.setRemarks(request.getRemarks());

        VolunteerAssignedTask updated =
                repository.save(task);

        return mapToResponse(updated);
    }

    @Override
    public void deleteTask(Long taskId) {

        repository.deleteById(taskId);
    }

    private VolunteerAssignedTaskResponse mapToResponse(
            VolunteerAssignedTask task) {

        VolunteerAssignedTaskResponse response =
                new VolunteerAssignedTaskResponse();

        response.setTaskId(task.getTaskId());
        response.setVolunteerId(task.getVolunteerId());
        response.setTaskTitle(task.getTaskTitle());
        response.setTaskDescription(task.getTaskDescription());
        response.setAssignedDate(task.getAssignedDate());
        response.setDueDate(task.getDueDate());
        response.setTaskStatus(task.getTaskStatus());
        response.setPriority(task.getPriority());
        response.setAssignedBy(task.getAssignedBy());
        response.setRemarks(task.getRemarks());
        response.setCreatedAt(task.getCreatedAt());
        response.setUpdatedAt(task.getUpdatedAt());

        return response;
    }
}