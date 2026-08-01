package com.ngo.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ngo.project.entity.ProjectBudget;

public interface ProjectBudgetRepository extends JpaRepository<ProjectBudget, Long> {

    List<ProjectBudget> findByProjectProjectId(Long projectId);

}