package com.ngo.project.service;

import java.util.List;

import com.ngo.project.entity.ProjectBudget;

public interface ProjectBudgetService {

    ProjectBudget saveBudget(ProjectBudget budget);

    List<ProjectBudget> getAllBudgets();

    ProjectBudget getBudgetById(Long budgetId);

    List<ProjectBudget> getBudgetByProjectId(Long projectId);

    ProjectBudget updateBudget(Long budgetId, ProjectBudget budget);

    void deleteBudget(Long budgetId);

}