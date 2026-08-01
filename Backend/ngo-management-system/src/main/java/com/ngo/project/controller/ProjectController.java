package com.ngo.project.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.project.entity.ProjectMaster;
import com.ngo.project.enums.ProjectStatus;
import com.ngo.project.service.ProjectService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public ResponseEntity<ProjectMaster> createProject(
            @Valid @RequestBody ProjectMaster project) {

        return new ResponseEntity<>(
                projectService.createProject(project),
                HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectMaster> updateProject(
            @PathVariable Long id,
            @Valid @RequestBody ProjectMaster project) {

        return ResponseEntity.ok(
                projectService.updateProject(id, project));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectMaster> getProjectById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                projectService.getProjectById(id));
    }

    @GetMapping
    public ResponseEntity<List<ProjectMaster>> getAllProjects() {

        return ResponseEntity.ok(
                projectService.getAllProjects());
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<ProjectMaster>> getProjectsByStatus(
            @PathVariable ProjectStatus status) {

        return ResponseEntity.ok(
                projectService.getProjectsByStatus(status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProject(
            @PathVariable Long id) {

        projectService.deleteProject(id);

        return ResponseEntity.ok("Project deleted successfully.");
    }

}