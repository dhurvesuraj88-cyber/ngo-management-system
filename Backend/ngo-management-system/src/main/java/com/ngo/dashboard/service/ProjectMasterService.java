package com.ngo.dashboard.service;

import java.util.List;

import com.ngo.dashboard.entity.ProjectDashboardMaster;

public interface ProjectMasterService {

    ProjectDashboardMaster saveProject(ProjectDashboardMaster project);

    List<ProjectDashboardMaster> getAllProjects();

    ProjectDashboardMaster getProjectById(Long id);

    ProjectDashboardMaster updateProject(Long id, ProjectDashboardMaster project);

    void deleteProject(Long id);
}