package com.ngo.volunteer.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ngo.volunteer.dto.request.VolunteerAssignedTaskRequest;
import com.ngo.volunteer.dto.response.VolunteerAssignedTaskResponse;
import com.ngo.volunteer.service.VolunteerAssignedTaskService;

@RestController
@RequestMapping("/api/volunteer-assigned-tasks")
public class VolunteerAssignedTaskController {

    private final VolunteerAssignedTaskService service;

    public VolunteerAssignedTaskController(
            VolunteerAssignedTaskService service) {

        this.service = service;
    }

    @PostMapping
    public ResponseEntity<VolunteerAssignedTaskResponse> createTask(
            @RequestBody VolunteerAssignedTaskRequest request) {

        return ResponseEntity.ok(
                service.createTask(request));
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<VolunteerAssignedTaskResponse> getTaskById(
            @PathVariable Long taskId) {

        return ResponseEntity.ok(
                service.getTaskById(taskId));
    }

    @GetMapping
    public ResponseEntity<List<VolunteerAssignedTaskResponse>> getAllTasks() {

        return ResponseEntity.ok(
                service.getAllTasks());
    }

    @GetMapping("/volunteer/{volunteerId}")
    public ResponseEntity<List<VolunteerAssignedTaskResponse>>
    getTasksByVolunteerId(
            @PathVariable Long volunteerId) {

        return ResponseEntity.ok(
                service.getTasksByVolunteerId(volunteerId));
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<VolunteerAssignedTaskResponse> updateTask(
            @PathVariable Long taskId,
            @RequestBody VolunteerAssignedTaskRequest request) {

        return ResponseEntity.ok(
                service.updateTask(taskId, request));
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<String> deleteTask(
            @PathVariable Long taskId) {

        service.deleteTask(taskId);

        return ResponseEntity.ok(
                "Volunteer Assigned Task Deleted Successfully");
    }
}