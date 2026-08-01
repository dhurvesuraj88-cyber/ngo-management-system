package com.ngo.project.serviceimpl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.exception.ResourceNotFoundException;
import com.ngo.project.entity.ProjectBudget;
import com.ngo.project.entity.ProjectMaster;

import com.ngo.project.repository.ProjectBudgetRepository;

import com.ngo.project.repository.ProjectRepository;
import com.ngo.project.service.ProjectBudgetService;

@Service
@Transactional
public class ProjectBudgetServiceImpl implements ProjectBudgetService {

    private final ProjectBudgetRepository budgetRepository;
    private final ProjectRepository projectRepository;

    public ProjectBudgetServiceImpl(ProjectBudgetRepository budgetRepository,
    		ProjectRepository projectRepository) {
        this.budgetRepository = budgetRepository;
        this.projectRepository = projectRepository;
    }

    @Override
    public ProjectBudget saveBudget(ProjectBudget budget) {

        ProjectMaster project = projectRepository.findById(
                budget.getProject().getProjectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Project not found with ID : "
                                + budget.getProject().getProjectId()));

        budget.setProject(project);

        calculateBudget(budget);

        return budgetRepository.save(budget);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectBudget> getAllBudgets() {
        return budgetRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public ProjectBudget getBudgetById(Long budgetId) {

        return budgetRepository.findById(budgetId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Budget not found with ID : " + budgetId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectBudget> getBudgetByProjectId(Long projectId) {

        projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Project not found with ID : " + projectId));

        return budgetRepository.findByProjectProjectId(projectId);
    }

    @Override
    public ProjectBudget updateBudget(Long budgetId, ProjectBudget budget) {

        ProjectBudget existing = budgetRepository.findById(budgetId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Budget not found with ID : " + budgetId));

        ProjectMaster project = projectRepository.findById(
                budget.getProject().getProjectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Project not found with ID : "
                                + budget.getProject().getProjectId()));

        existing.setProject(project);
        existing.setAllocatedAmount(budget.getAllocatedAmount());
        existing.setUtilizedAmount(budget.getUtilizedAmount());
        existing.setApprovedBy(budget.getApprovedBy());
        existing.setApprovedDate(budget.getApprovedDate());
        existing.setStatus(budget.getStatus());
        existing.setRemarks(budget.getRemarks());

        calculateBudget(existing);

        return budgetRepository.save(existing);
    }

    @Override
    public void deleteBudget(Long budgetId) {

        ProjectBudget budget = budgetRepository.findById(budgetId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Budget not found with ID : " + budgetId));

        budgetRepository.delete(budget);
    }

    /**
     * Calculate utilized and remaining amount.
     */
    private void calculateBudget(ProjectBudget budget) {

        BigDecimal utilized = budget.getUtilizedAmount() == null
                ? BigDecimal.ZERO
                : budget.getUtilizedAmount();

        budget.setUtilizedAmount(utilized);

        if (budget.getAllocatedAmount().compareTo(utilized) < 0) {
            throw new IllegalArgumentException(
                    "Utilized amount cannot be greater than allocated amount.");
        }

        budget.setRemainingAmount(
                budget.getAllocatedAmount().subtract(utilized));
    }
}