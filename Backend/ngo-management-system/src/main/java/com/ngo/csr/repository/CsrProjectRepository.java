package com.ngo.csr.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.csr.entity.CsrProject;
import com.ngo.csr.enums.ProjectStatus;

@Repository
public interface CsrProjectRepository extends JpaRepository<CsrProject, Long> {
    List<CsrProject> findByCsrPartner_CsrPartnerId(Long csrPartnerId);
    List<CsrProject> findByProjectStatus(ProjectStatus status);
}
