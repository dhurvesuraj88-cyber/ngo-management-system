package com.ngo.project.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.project.entity.ProjectMaster;
import com.ngo.project.entity.ProjectTeam;
import com.ngo.project.repository.ProjectRepository;
import com.ngo.project.repository.ProjectTeamRepository;
import com.ngo.project.service.ProjectTeamService;

@Service
public class ProjectTeamServiceImpl implements ProjectTeamService {

    private final ProjectTeamRepository teamRepository;
    private final ProjectRepository projectRepository;

    public ProjectTeamServiceImpl(ProjectTeamRepository teamRepository,
                                  ProjectRepository projectRepository) {
        this.teamRepository = teamRepository;
        this.projectRepository = projectRepository;
    }

    @Override
    public ProjectTeam save(ProjectTeam team) {

        ProjectMaster project = projectRepository.findById(team.getProject().getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        team.setProject(project);

        return teamRepository.save(team);
    }

    @Override
    public List<ProjectTeam> getAll() {
        return teamRepository.findAll();
    }

    @Override
    public ProjectTeam getById(Long assignmentId) {

        return teamRepository.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Project Team assignment not found"));
    }

    @Override
    public List<ProjectTeam> getByProject(Long projectId) {
        return teamRepository.findByProjectProjectId(projectId);
    }

    @Override
    public List<ProjectTeam> getByMember(Long memberId) {
        return teamRepository.findByMemberId(memberId);
    }

    @Override
    public ProjectTeam update(Long assignmentId, ProjectTeam team) {

        ProjectTeam existing = getById(assignmentId);

        ProjectMaster project = projectRepository.findById(team.getProject().getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        existing.setProject(project);
        existing.setMemberId(team.getMemberId());
        existing.setMemberRole(team.getMemberRole());
        existing.setAssignedDate(team.getAssignedDate());
        existing.setRelievedDate(team.getRelievedDate());
        existing.setStatus(team.getStatus());

        return teamRepository.save(existing);
    }

    @Override
    public void delete(Long assignmentId) {

        ProjectTeam team = getById(assignmentId);

        teamRepository.delete(team);
    }

}