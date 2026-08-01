package com.ngo.dashboard.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.ngo.dashboard.entity.ProjectDashboardMaster;
import com.ngo.dashboard.service.ProjectMasterService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/dash/project-dashboard")
@RequiredArgsConstructor
@Validated
@CrossOrigin("*")
public class ProjectMasterController {

    private final ProjectMasterService service;

    @PostMapping
    public ResponseEntity<ProjectDashboardMaster> saveProject(
            @Valid @RequestBody ProjectDashboardMaster project) {

        return new ResponseEntity<>(service.saveProject(project), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProjectDashboardMaster>> getAllProjects() {

        return ResponseEntity.ok(service.getAllProjects());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectDashboardMaster> getProjectById(@PathVariable Long id) {

        return ResponseEntity.ok(service.getProjectById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectDashboardMaster> updateProject(
            @PathVariable Long id,
            @Valid @RequestBody ProjectDashboardMaster project) {

        return ResponseEntity.ok(service.updateProject(id, project));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProject(@PathVariable Long id) {

        service.deleteProject(id);

        return ResponseEntity.ok("Project deleted successfully.");
    }
}