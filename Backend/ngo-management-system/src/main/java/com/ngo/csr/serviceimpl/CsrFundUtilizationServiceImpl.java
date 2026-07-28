package com.ngo.csr.serviceimpl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.csr.entity.CsrFundUtilization;
import com.ngo.csr.entity.CsrProject;
import com.ngo.csr.repository.CsrFundUtilizationRepository;
import com.ngo.csr.repository.CsrProjectRepository;
import com.ngo.csr.service.CsrFundUtilizationService;

@Service
public class CsrFundUtilizationServiceImpl implements CsrFundUtilizationService {

    private final CsrFundUtilizationRepository repository;
    private final CsrProjectRepository projectRepository;

    public CsrFundUtilizationServiceImpl(CsrFundUtilizationRepository repository, CsrProjectRepository projectRepository) {
        this.repository = repository;
        this.projectRepository = projectRepository;
    }

    @Override
    public CsrFundUtilization recordUtilization(CsrFundUtilization utilization) {
        if (utilization.getUtilizationPercentage() == null && utilization.getCsrProject() != null && utilization.getCsrProject().getCsrProjectId() != null) {
            CsrProject project = projectRepository.findById(utilization.getCsrProject().getCsrProjectId()).orElse(null);
            if (project != null && project.getSanctionedAmount() != null && project.getSanctionedAmount().compareTo(BigDecimal.ZERO) > 0 && utilization.getUtilizedAmount() != null) {
                BigDecimal pct = utilization.getUtilizedAmount()
                        .multiply(new BigDecimal("100"))
                        .divide(project.getSanctionedAmount(), 2, RoundingMode.HALF_UP);
                utilization.setUtilizationPercentage(pct);
            }
        }
        return repository.save(utilization);
    }

    @Override
    public List<CsrFundUtilization> getAllUtilizations() {
        return repository.findAll();
    }

    @Override
    public CsrFundUtilization getUtilizationById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("CSR Fund Utilization record not found with id: " + id));
    }

    @Override
    public List<CsrFundUtilization> getUtilizationsByProjectId(Long projectId) {
        return repository.findByCsrProject_CsrProjectId(projectId);
    }

    @Override
    public CsrFundUtilization updateUtilization(Long id, CsrFundUtilization utilization) {
        CsrFundUtilization existing = getUtilizationById(id);
        existing.setUtilizationDate(utilization.getUtilizationDate());
        existing.setExpenseCategory(utilization.getExpenseCategory());
        existing.setUtilizedAmount(utilization.getUtilizedAmount());
        existing.setUtilizationPercentage(utilization.getUtilizationPercentage());
        existing.setDescription(utilization.getDescription());
        existing.setApprovedBy(utilization.getApprovedBy());
        if (utilization.getCsrProject() != null) {
            existing.setCsrProject(utilization.getCsrProject());
        }
        return repository.save(existing);
    }

    @Override
    public void deleteUtilization(Long id) {
        repository.deleteById(id);
    }
}
