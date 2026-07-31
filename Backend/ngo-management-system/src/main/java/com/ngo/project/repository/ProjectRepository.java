package com.ngo.project.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ngo.project.entity.ProjectMaster;
import com.ngo.project.enums.ProjectStatus;

public interface ProjectRepository extends JpaRepository<ProjectMaster, Long> {

    Optional<ProjectMaster> findByProjectCode(String projectCode);

    boolean existsByProjectCode(String projectCode);

    boolean existsByProjectName(String projectName);

    List<ProjectMaster> findByStatus(ProjectStatus status);

}