package com.ngo.project.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.exception.DuplicateResourceException;
import com.ngo.exception.ResourceNotFoundException;
import com.ngo.project.entity.ProjectMaster;
import com.ngo.project.enums.ProjectStatus;
import com.ngo.project.repository.ProjectRepository;
import com.ngo.project.service.ProjectService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository repository;

    @Override
    public ProjectMaster createProject(ProjectMaster project) {

        if (repository.existsByProjectCode(project.getProjectCode())) {
            throw new DuplicateResourceException("Project code already exists.");
        }

        if (repository.existsByProjectName(project.getProjectName())) {
            throw new DuplicateResourceException("Project name already exists.");
        }

        return repository.save(project);
    }

    @Override
    public ProjectMaster updateProject(Long id, ProjectMaster project) {

        ProjectMaster existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found."));

        existing.setProjectName(project.getProjectName());
        existing.setDescription(project.getDescription());
        existing.setProjectType(project.getProjectType());
        existing.setStartDate(project.getStartDate());
        existing.setEndDate(project.getEndDate());
        existing.setLocation(project.getLocation());
        existing.setEstimatedBudget(project.getEstimatedBudget());
        existing.setProjectManagerId(project.getProjectManagerId());
        existing.setStatus(project.getStatus());

        return repository.save(existing);
    }

    @Override
    public ProjectMaster getProjectById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found."));
    }

    @Override
    public List<ProjectMaster> getAllProjects() {
        return repository.findAll();
    }

    @Override
    public List<ProjectMaster> getProjectsByStatus(ProjectStatus status) {
        return repository.findByStatus(status);
    }

    @Override
    public void deleteProject(Long id) {

        ProjectMaster project = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found."));

        repository.delete(project);
    }

}