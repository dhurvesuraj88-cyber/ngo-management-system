package com.ngo.project.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.project.entity.ProjectProgress;
import com.ngo.project.service.ProjectProgressService;

@RestController
@RequestMapping("/api/project-progress")
@CrossOrigin(origins = "*")
public class ProjectProgressController {

    private final ProjectProgressService progressService;

    public ProjectProgressController(ProjectProgressService progressService) {
        this.progressService = progressService;
    }

    @PostMapping
    public ResponseEntity<ProjectProgress> save(@RequestBody ProjectProgress progress) {

        return new ResponseEntity<>(progressService.save(progress), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProjectProgress>> getAll() {

        return ResponseEntity.ok(progressService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectProgress> getById(@PathVariable Long id) {

        return ResponseEntity.ok(progressService.getById(id));
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<ProjectProgress>> getByProject(@PathVariable Long projectId) {

        return ResponseEntity.ok(progressService.getByProject(projectId));
    }

    @GetMapping("/milestone/{milestoneId}")
    public ResponseEntity<List<ProjectProgress>> getByMilestone(@PathVariable Long milestoneId) {

        return ResponseEntity.ok(progressService.getByMilestone(milestoneId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectProgress> update(@PathVariable Long id,
                                                  @RequestBody ProjectProgress progress) {

        return ResponseEntity.ok(progressService.update(id, progress));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {

        progressService.delete(id);

        return ResponseEntity.ok("Project Progress deleted successfully.");
    }

}