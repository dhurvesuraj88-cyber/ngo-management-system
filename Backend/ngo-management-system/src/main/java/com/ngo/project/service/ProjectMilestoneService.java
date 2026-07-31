package com.ngo.project.service;

import java.util.List;

import com.ngo.project.entity.ProjectMilestone;

public interface ProjectMilestoneService {

    ProjectMilestone save(ProjectMilestone milestone);

    List<ProjectMilestone> getAll();

    ProjectMilestone getById(Long milestoneId);

    List<ProjectMilestone> getByProject(Long projectId);

    ProjectMilestone update(Long milestoneId, ProjectMilestone milestone);

    void delete(Long milestoneId);

}