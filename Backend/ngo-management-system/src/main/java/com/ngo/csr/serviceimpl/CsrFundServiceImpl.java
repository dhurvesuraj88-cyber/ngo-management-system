package com.ngo.csr.serviceimpl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.csr.entity.CsrFund;
import com.ngo.csr.entity.CsrProject;
import com.ngo.csr.repository.CsrFundRepository;
import com.ngo.csr.repository.CsrProjectRepository;
import com.ngo.csr.service.CsrFundService;

@Service
public class CsrFundServiceImpl implements CsrFundService {

    private final CsrFundRepository repository;
    private final CsrProjectRepository projectRepository;

    public CsrFundServiceImpl(CsrFundRepository repository, CsrProjectRepository projectRepository) {
        this.repository = repository;
        this.projectRepository = projectRepository;
    }

    @Override
    @Transactional
    public CsrFund recordFund(CsrFund fund) {
        CsrFund savedFund = repository.save(fund);
        if (fund.getCsrProject() != null && fund.getCsrProject().getCsrProjectId() != null) {
            CsrProject project = projectRepository.findById(fund.getCsrProject().getCsrProjectId()).orElse(null);
            if (project != null && fund.getAmountReceived() != null) {
                BigDecimal currentReleased = project.getReleasedAmount() != null ? project.getReleasedAmount() : BigDecimal.ZERO;
                project.setReleasedAmount(currentReleased.add(fund.getAmountReceived()));
                projectRepository.save(project);
            }
        }
        return savedFund;
    }

    @Override
    public List<CsrFund> getAllFunds() {
        return repository.findAll();
    }

    @Override
    public CsrFund getFundById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("CSR Fund record not found with id: " + id));
    }

    @Override
    public List<CsrFund> getFundsByProjectId(Long projectId) {
        return repository.findByCsrProject_CsrProjectId(projectId);
    }

    @Override
    public List<CsrFund> getFundsByPartnerId(Long partnerId) {
        return repository.findByCsrPartner_CsrPartnerId(partnerId);
    }

    @Override
    public CsrFund updateFund(Long id, CsrFund fund) {
        CsrFund existing = getFundById(id);
        existing.setTransactionDate(fund.getTransactionDate());
        existing.setAmountReceived(fund.getAmountReceived());
        existing.setPaymentMode(fund.getPaymentMode());
        existing.setTransactionReference(fund.getTransactionReference());
        existing.setReceiptNumber(fund.getReceiptNumber());
        existing.setRemarks(fund.getRemarks());
        if (fund.getCsrProject() != null) {
            existing.setCsrProject(fund.getCsrProject());
        }
        if (fund.getCsrPartner() != null) {
            existing.setCsrPartner(fund.getCsrPartner());
        }
        return repository.save(existing);
    }

    @Override
    public void deleteFund(Long id) {
        repository.deleteById(id);
    }
}
