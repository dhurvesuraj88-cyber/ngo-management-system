package com.ngo.project.service;

import java.util.List;

import com.ngo.project.entity.ProjectProgress;

public interface ProjectProgressService {

    ProjectProgress save(ProjectProgress progress);

    List<ProjectProgress> getAll();

    ProjectProgress getById(Long progressId);

    List<ProjectProgress> getByProject(Long projectId);

    List<ProjectProgress> getByMilestone(Long milestoneId);

    ProjectProgress update(Long progressId, ProjectProgress progress);

    void delete(Long progressId);

}