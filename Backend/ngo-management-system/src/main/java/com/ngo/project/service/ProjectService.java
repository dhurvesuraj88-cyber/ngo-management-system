package com.ngo.project.service;

import java.util.List;

import com.ngo.project.entity.ProjectMaster;
import com.ngo.project.enums.ProjectStatus;

public interface ProjectService {

    ProjectMaster createProject(ProjectMaster project);

    ProjectMaster updateProject(Long id, ProjectMaster project);

    ProjectMaster getProjectById(Long id);

    List<ProjectMaster> getAllProjects();

    List<ProjectMaster> getProjectsByStatus(ProjectStatus status);

    void deleteProject(Long id);

}