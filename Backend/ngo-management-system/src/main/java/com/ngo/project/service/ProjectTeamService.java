package com.ngo.project.service;

import java.util.List;

import com.ngo.project.entity.ProjectTeam;

public interface ProjectTeamService {

    ProjectTeam save(ProjectTeam team);

    List<ProjectTeam> getAll();

    ProjectTeam getById(Long assignmentId);

    List<ProjectTeam> getByProject(Long projectId);

    List<ProjectTeam> getByMember(Long memberId);

    ProjectTeam update(Long assignmentId, ProjectTeam team);

    void delete(Long assignmentId);

}