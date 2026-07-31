package com.ngo.project.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.project.entity.ProjectMaster;
import com.ngo.project.entity.ProjectMilestone;
import com.ngo.project.repository.ProjectRepository;
import com.ngo.project.repository.ProjectMilestoneRepository;
import com.ngo.project.service.ProjectMilestoneService;

@Service
public class ProjectMilestoneServiceImpl implements ProjectMilestoneService {

    private final ProjectMilestoneRepository milestoneRepository;
    private final ProjectRepository projectRepository;

    public ProjectMilestoneServiceImpl(ProjectMilestoneRepository milestoneRepository,
                                       ProjectRepository projectRepository) {
        this.milestoneRepository = milestoneRepository;
        this.projectRepository = projectRepository;
    }

    @Override
    public ProjectMilestone save(ProjectMilestone milestone) {

        ProjectMaster project = projectRepository.findById(
                milestone.getProject().getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        milestone.setProject(project);

        return milestoneRepository.save(milestone);
    }

    @Override
    public List<ProjectMilestone> getAll() {
        return milestoneRepository.findAll();
    }

    @Override
    public ProjectMilestone getById(Long milestoneId) {

        return milestoneRepository.findById(milestoneId)
                .orElseThrow(() -> new RuntimeException("Project Milestone not found"));
    }

    @Override
    public List<ProjectMilestone> getByProject(Long projectId) {
        return milestoneRepository.findByProjectProjectId(projectId);
    }

    @Override
    public ProjectMilestone update(Long milestoneId, ProjectMilestone milestone) {

        ProjectMilestone existing = getById(milestoneId);

        ProjectMaster project = projectRepository.findById(
                milestone.getProject().getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        existing.setProject(project);
        existing.setMilestoneName(milestone.getMilestoneName());
        existing.setDescription(milestone.getDescription());
        existing.setTargetDate(milestone.getTargetDate());
        existing.setCompletedDate(milestone.getCompletedDate());
        existing.setCompletionPercentage(milestone.getCompletionPercentage());
        existing.setStatus(milestone.getStatus());

        return milestoneRepository.save(existing);
    }

    @Override
    public void delete(Long milestoneId) {

        ProjectMilestone milestone = getById(milestoneId);

        milestoneRepository.delete(milestone);
    }

}