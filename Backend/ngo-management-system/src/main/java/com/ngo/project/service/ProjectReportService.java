package com.ngo.project.service;

import java.util.List;

import com.ngo.project.entity.ProjectReport;

public interface ProjectReportService {

    ProjectReport save(ProjectReport report);

    ProjectReport update(Long id, ProjectReport report);

    ProjectReport getById(Long id);

    List<ProjectReport> getAll();

    List<ProjectReport> getByProject(Long projectId);

    void delete(Long id);

}