package com.ngo.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ngo.project.entity.ProjectReport;

public interface ProjectReportRepository extends JpaRepository<ProjectReport, Long> {

    List<ProjectReport> findByProjectProjectId(Long projectId);

}