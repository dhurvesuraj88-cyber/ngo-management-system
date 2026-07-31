package com.ngo.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ngo.project.entity.ProjectTeam;

public interface ProjectTeamRepository extends JpaRepository<ProjectTeam, Long> {

    List<ProjectTeam> findByProjectProjectId(Long projectId);

    List<ProjectTeam> findByMemberId(Long memberId);

}