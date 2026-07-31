package com.ngo.project.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.project.entity.ProjectMaster;
import com.ngo.project.entity.ProjectMilestone;
import com.ngo.project.entity.ProjectProgress;
import com.ngo.project.repository.ProjectRepository;
import com.ngo.project.repository.ProjectMilestoneRepository;
import com.ngo.project.repository.ProjectProgressRepository;
import com.ngo.project.service.ProjectProgressService;

@Service
public class ProjectProgressServiceImpl implements ProjectProgressService {

    private final ProjectProgressRepository progressRepository;
    private final ProjectRepository projectRepository;
    private final ProjectMilestoneRepository milestoneRepository;

    public ProjectProgressServiceImpl(ProjectProgressRepository progressRepository,
                                      ProjectRepository projectRepository,
                                      ProjectMilestoneRepository milestoneRepository) {

        this.progressRepository = progressRepository;
        this.projectRepository = projectRepository;
        this.milestoneRepository = milestoneRepository;
    }

    @Override
    public ProjectProgress save(ProjectProgress progress) {

        ProjectMaster project = projectRepository.findById(
                progress.getProject().getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        ProjectMilestone milestone = milestoneRepository.findById(
                progress.getMilestone().getMilestoneId())
                .orElseThrow(() -> new RuntimeException("Milestone not found"));

        progress.setProject(project);
        progress.setMilestone(milestone);

        return progressRepository.save(progress);
    }

    @Override
    public List<ProjectProgress> getAll() {
        return progressRepository.findAll();
    }

    @Override
    public ProjectProgress getById(Long progressId) {

        return progressRepository.findById(progressId)
                .orElseThrow(() -> new RuntimeException("Project Progress not found"));
    }

    @Override
    public List<ProjectProgress> getByProject(Long projectId) {
        return progressRepository.findByProjectProjectId(projectId);
    }

    @Override
    public List<ProjectProgress> getByMilestone(Long milestoneId) {
        return progressRepository.findByMilestoneMilestoneId(milestoneId);
    }

    @Override
    public ProjectProgress update(Long progressId, ProjectProgress progress) {

        ProjectProgress existing = getById(progressId);

        ProjectMaster project = projectRepository.findById(
                progress.getProject().getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        ProjectMilestone milestone = milestoneRepository.findById(
                progress.getMilestone().getMilestoneId())
                .orElseThrow(() -> new RuntimeException("Milestone not found"));

        existing.setProject(project);
        existing.setMilestone(milestone);
        existing.setUpdateDate(progress.getUpdateDate());
        existing.setProgressPercentage(progress.getProgressPercentage());
        existing.setWorkCompleted(progress.getWorkCompleted());
        existing.setIssues(progress.getIssues());
        existing.setUpdatedBy(progress.getUpdatedBy());

        return progressRepository.save(existing);
    }

    @Override
    public void delete(Long progressId) {

        ProjectProgress progress = getById(progressId);

        progressRepository.delete(progress);
    }

}