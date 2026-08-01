package com.ngo.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ngo.project.entity.ProjectProgress;

public interface ProjectProgressRepository extends JpaRepository<ProjectProgress, Long> {

    List<ProjectProgress> findByProjectProjectId(Long projectId);

    List<ProjectProgress> findByMilestoneMilestoneId(Long milestoneId);

}