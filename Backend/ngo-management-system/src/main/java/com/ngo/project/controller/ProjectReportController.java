package com.ngo.project.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.ngo.project.entity.ProjectReport;
import com.ngo.project.service.ProjectReportService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/project-reports")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ProjectReportController {

    private final ProjectReportService reportService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProjectReport save(@RequestBody ProjectReport report) {
        return reportService.save(report);
    }

    @GetMapping
    public List<ProjectReport> getAll() {
        return reportService.getAll();
    }

    @GetMapping("/{id}")
    public ProjectReport getById(@PathVariable Long id) {
        return reportService.getById(id);
    }

    @GetMapping("/project/{projectId}")
    public List<ProjectReport> getByProject(@PathVariable Long projectId) {
        return reportService.getByProject(projectId);
    }

    @PutMapping("/{id}")
    public ProjectReport update(@PathVariable Long id,
                                @RequestBody ProjectReport report) {
        return reportService.update(id, report);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        reportService.delete(id);
    }
}