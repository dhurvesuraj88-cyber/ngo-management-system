package com.ngo.dashboard.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.dashboard.entity.ProjectDashboardMaster;

@Repository
public interface ProjectMasterRepository extends JpaRepository<ProjectDashboardMaster, Long> {

    Optional<ProjectDashboardMaster> findByProjectCode(String projectCode);

    boolean existsByProjectCode(String projectCode);
}