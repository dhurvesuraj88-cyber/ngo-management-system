package com.ngo.csr.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.csr.entity.CsrProject;
import com.ngo.csr.repository.CsrProjectRepository;
import com.ngo.csr.service.CsrProjectService;

@Service
public class CsrProjectServiceImpl implements CsrProjectService {

    private final CsrProjectRepository repository;

    public CsrProjectServiceImpl(CsrProjectRepository repository) {
        this.repository = repository;
    }

    @Override
    public CsrProject createProject(CsrProject project) {
        return repository.save(project);
    }

    @Override
    public List<CsrProject> getAllProjects() {
        return repository.findAll();
    }

    @Override
    public CsrProject getProjectById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("CSR Project not found with id: " + id));
    }

    @Override
    public List<CsrProject> getProjectsByPartnerId(Long partnerId) {
        return repository.findByCsrPartner_CsrPartnerId(partnerId);
    }

    @Override
    public CsrProject updateProject(Long id, CsrProject project) {
        CsrProject existing = getProjectById(id);
        existing.setProjectName(project.getProjectName());
        existing.setObjective(project.getObjective());
        existing.setSanctionedAmount(project.getSanctionedAmount());
        if (project.getReleasedAmount() != null) {
            existing.setReleasedAmount(project.getReleasedAmount());
        }
        existing.setStartDate(project.getStartDate());
        existing.setEndDate(project.getEndDate());
        existing.setProjectStatus(project.getProjectStatus());
        existing.setBeneficiariesTarget(project.getBeneficiariesTarget());
        if (project.getCsrPartner() != null) {
            existing.setCsrPartner(project.getCsrPartner());
        }
        return repository.save(existing);
    }

    @Override
    public void deleteProject(Long id) {
        repository.deleteById(id);
    }
}
