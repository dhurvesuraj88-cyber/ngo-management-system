package com.ngo.project.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.project.entity.ProjectMilestone;
import com.ngo.project.service.ProjectMilestoneService;

@RestController
@RequestMapping("/api/project-milestones")
@CrossOrigin(origins = "*")
public class ProjectMilestoneController {

    private final ProjectMilestoneService milestoneService;

    public ProjectMilestoneController(ProjectMilestoneService milestoneService) {
        this.milestoneService = milestoneService;
    }

    @PostMapping
    public ResponseEntity<ProjectMilestone> save(@RequestBody ProjectMilestone milestone) {

        return new ResponseEntity<>(milestoneService.save(milestone), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProjectMilestone>> getAll() {

        return ResponseEntity.ok(milestoneService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectMilestone> getById(@PathVariable Long id) {

        return ResponseEntity.ok(milestoneService.getById(id));
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<ProjectMilestone>> getByProject(@PathVariable Long projectId) {

        return ResponseEntity.ok(milestoneService.getByProject(projectId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectMilestone> update(@PathVariable Long id,
                                                   @RequestBody ProjectMilestone milestone) {

        return ResponseEntity.ok(milestoneService.update(id, milestone));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {

        milestoneService.delete(id);

        return ResponseEntity.ok("Project Milestone deleted successfully.");
    }

}