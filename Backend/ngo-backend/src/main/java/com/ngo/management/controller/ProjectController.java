package com.ngo.management.controller;

import com.ngo.management.model.Project;
import com.ngo.management.repository.ProjectRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*")
public class ProjectController {

    private final ProjectRepository projectRepo;

    public ProjectController(ProjectRepository projectRepo) {
        this.projectRepo = projectRepo;
    }

    @GetMapping
    public List<Project> getAllProjects(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String status) {
        return projectRepo.findAll().stream()
                .filter(p -> search == null || search.trim().isEmpty() ||
                        (p.getName() != null && p.getName().toLowerCase().contains(search.toLowerCase())) ||
                        (p.getLeader() != null && p.getLeader().toLowerCase().contains(search.toLowerCase())) ||
                        (p.getLocation() != null && p.getLocation().toLowerCase().contains(search.toLowerCase())))
                .filter(p -> status == null || status.trim().isEmpty() || "All".equalsIgnoreCase(status) || (p.getStatus() != null && p.getStatus().equalsIgnoreCase(status)))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable Long id) {
        return projectRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Project createProject(@RequestBody Project project) {
        if (project.getSpent() == null) project.setSpent(0.0);
        if (project.getBeneficiariesReached() == null) project.setBeneficiariesReached(0);
        if (project.getStatus() == null) project.setStatus("In Progress");
        if (project.getProgressPercentage() == null && project.getBudget() != null && project.getBudget() > 0) {
            project.setProgressPercentage((int) Math.min(100, Math.round(((project.getSpent() != null ? project.getSpent() : 0.0) / project.getBudget()) * 100)));
        }
        if (project.getProjectReportSummary() == null) {
            project.setProjectReportSummary("Project active with regular monitoring and milestone tracking.");
        }
        if (project.getProjectReportUrl() == null && project.getName() != null) {
            String safeName = project.getName().replaceAll("[^a-zA-Z0-9]", "_").toLowerCase();
            project.setProjectReportUrl("https://sanwaad.org/reports/project_" + safeName + "_report.pdf");
        }
        return projectRepo.save(project);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Project> updateProject(@PathVariable Long id, @RequestBody Project updated) {
        return projectRepo.findById(id).map(p -> {
            p.setName(updated.getName());
            p.setLeader(updated.getLeader());
            p.setLocation(updated.getLocation());
            p.setBudget(updated.getBudget());
            p.setSpent(updated.getSpent());
            p.setBeneficiariesTarget(updated.getBeneficiariesTarget());
            p.setBeneficiariesReached(updated.getBeneficiariesReached());
            p.setStatus(updated.getStatus());
            p.setStartDate(updated.getStartDate());
            p.setEndDate(updated.getEndDate());
            p.setProjectReportSummary(updated.getProjectReportSummary());
            p.setProjectReportUrl(updated.getProjectReportUrl());
            p.setReportDate(updated.getReportDate());
            p.setProgressPercentage(updated.getProgressPercentage());
            p.setProgressMilestones(updated.getProgressMilestones());
            return ResponseEntity.ok(projectRepo.save(p));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        if (projectRepo.existsById(id)) {
            projectRepo.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
