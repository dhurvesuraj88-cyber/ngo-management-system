package com.ngo.csr.service;

import java.util.List;

import com.ngo.csr.entity.CsrProject;

public interface CsrProjectService {
    CsrProject createProject(CsrProject project);
    List<CsrProject> getAllProjects();
    CsrProject getProjectById(Long id);
    List<CsrProject> getProjectsByPartnerId(Long partnerId);
    CsrProject updateProject(Long id, CsrProject project);
    void deleteProject(Long id);
}
