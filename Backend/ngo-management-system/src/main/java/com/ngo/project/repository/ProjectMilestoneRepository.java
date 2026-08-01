package com.ngo.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ngo.project.entity.ProjectMilestone;

public interface ProjectMilestoneRepository extends JpaRepository<ProjectMilestone, Long> {

    List<ProjectMilestone> findByProjectProjectId(Long projectId);

}