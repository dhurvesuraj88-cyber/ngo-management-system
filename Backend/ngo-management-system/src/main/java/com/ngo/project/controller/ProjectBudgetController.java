package com.ngo.project.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.ngo.compliance.common.ApiResponse;
import com.ngo.project.entity.ProjectBudget;
import com.ngo.project.service.ProjectBudgetService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/project-budgets")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProjectBudgetController {

    private final ProjectBudgetService projectBudgetService;

    /**
     * Create Budget
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ProjectBudget> saveBudget(
            @Valid @RequestBody ProjectBudget budget) {

        return ApiResponse.success(
                "Project budget created successfully.",
                projectBudgetService.saveBudget(budget));
    }

    /**
     * Get All Budgets
     */
    @GetMapping
    public ApiResponse<List<ProjectBudget>> getAllBudgets() {

        return ApiResponse.success(
                "Project budgets fetched successfully.",
                projectBudgetService.getAllBudgets());
    }

    /**
     * Get Budget By Id
     */
    @GetMapping("/{budgetId}")
    public ApiResponse<ProjectBudget> getBudgetById(
            @PathVariable Long budgetId) {

        return ApiResponse.success(
                "Project budget fetched successfully.",
                projectBudgetService.getBudgetById(budgetId));
    }

    /**
     * Get Budgets By Project Id
     */
    @GetMapping("/project/{projectId}")
    public ApiResponse<List<ProjectBudget>> getBudgetByProjectId(
            @PathVariable Long projectId) {

        return ApiResponse.success(
                "Project budgets fetched successfully.",
                projectBudgetService.getBudgetByProjectId(projectId));
    }

    /**
     * Update Budget
     */
    @PutMapping("/{budgetId}")
    public ApiResponse<ProjectBudget> updateBudget(
            @PathVariable Long budgetId,
            @Valid @RequestBody ProjectBudget budget) {

        return ApiResponse.success(
                "Project budget updated successfully.",
                projectBudgetService.updateBudget(budgetId, budget));
    }

    /**
     * Delete Budget
     */
    @DeleteMapping("/{budgetId}")
    public ApiResponse<Void> deleteBudget(
            @PathVariable Long budgetId) {

        projectBudgetService.deleteBudget(budgetId);

        return ApiResponse.success(
                "Project budget deleted successfully.",
                null);
    }
}