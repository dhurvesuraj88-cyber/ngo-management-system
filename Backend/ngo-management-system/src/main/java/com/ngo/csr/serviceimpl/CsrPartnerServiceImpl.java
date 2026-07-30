package com.ngo.csr.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.csr.entity.CsrPartnerMaster;
import com.ngo.csr.repository.CsrPartnerMasterRepository;
import com.ngo.csr.service.CsrPartnerService;

@Service
public class CsrPartnerServiceImpl implements CsrPartnerService {

    private final CsrPartnerMasterRepository repository;

    public CsrPartnerServiceImpl(CsrPartnerMasterRepository repository) {
        this.repository = repository;
    }

    @Override
    public CsrPartnerMaster createPartner(CsrPartnerMaster partner) {
        return repository.save(partner);
    }

    @Override
    public List<CsrPartnerMaster> getAllPartners() {
        return repository.findAll();
    }

    @Override
    public CsrPartnerMaster getPartnerById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("CSR Partner not found with id: " + id));
    }

    @Override
    public CsrPartnerMaster updatePartner(Long id, CsrPartnerMaster partner) {
        CsrPartnerMaster existing = getPartnerById(id);
        existing.setPartnerCode(partner.getPartnerCode());
        existing.setCompanyName(partner.getCompanyName());
        existing.setContactPerson(partner.getContactPerson());
        existing.setDesignation(partner.getDesignation());
        existing.setEmail(partner.getEmail());
        existing.setPhone(partner.getPhone());
        existing.setWebsite(partner.getWebsite());
        existing.setAddress(partner.getAddress());
        existing.setCity(partner.getCity());
        existing.setState(partner.getState());
        existing.setCountry(partner.getCountry());
        existing.setPartnershipStartDate(partner.getPartnershipStartDate());
        existing.setPartnershipEndDate(partner.getPartnershipEndDate());
        existing.setStatus(partner.getStatus());
        existing.setRemarks(partner.getRemarks());
        return repository.save(existing);
    }

    @Override
    public void deletePartner(Long id) {
        repository.deleteById(id);
    }
}
