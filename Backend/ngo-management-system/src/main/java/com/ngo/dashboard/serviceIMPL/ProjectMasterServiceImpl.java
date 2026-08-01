package com.ngo.dashboard.serviceIMPL;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.dashboard.entity.ProjectDashboardMaster;
import com.ngo.dashboard.repository.ProjectMasterRepository;
import com.ngo.dashboard.service.ProjectMasterService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjectMasterServiceImpl implements ProjectMasterService {

    private final ProjectMasterRepository repository;

    @Override
    public ProjectDashboardMaster saveProject(ProjectDashboardMaster project) {

        if (repository.existsByProjectCode(project.getProjectCode())) {
            throw new RuntimeException("Project Code already exists.");
        }

        return repository.save(project);
    }

    @Override
    public List<ProjectDashboardMaster> getAllProjects() {
        return repository.findAll();
    }

    @Override
    public ProjectDashboardMaster getProjectById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with id : " + id));
    }

    @Override
    public ProjectDashboardMaster updateProject(Long id, ProjectDashboardMaster project) {

        ProjectDashboardMaster existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with id : " + id));

        existing.setProjectCode(project.getProjectCode());
        existing.setProjectName(project.getProjectName());
        existing.setStartDate(project.getStartDate());
        existing.setEndDate(project.getEndDate());
        existing.setProjectManagerId(project.getProjectManagerId());
        existing.setEstimatedBudget(project.getEstimatedBudget());
        existing.setStatus(project.getStatus());

        return repository.save(existing);
    }

    @Override
    public void deleteProject(Long id) {

        ProjectDashboardMaster existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with id : " + id));

        repository.delete(existing);
    }
}