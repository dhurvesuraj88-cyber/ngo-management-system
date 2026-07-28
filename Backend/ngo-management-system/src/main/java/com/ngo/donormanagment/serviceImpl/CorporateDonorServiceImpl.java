package com.ngo.donormanagment.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.donormanagment.dto.CorporateDonorRequest;
import com.ngo.donormanagment.entity.CorporateDonor;
import com.ngo.donormanagment.repository.CorporateDonorRepository;
import com.ngo.donormanagment.service.CorporateDonorService;

@Service
public class CorporateDonorServiceImpl implements CorporateDonorService {

    private final CorporateDonorRepository repository;

    public CorporateDonorServiceImpl(CorporateDonorRepository repository) {
        this.repository = repository;
    }

    @Override
    public CorporateDonor createDonor(CorporateDonorRequest request) {

        CorporateDonor donor = new CorporateDonor();

        donor.setCompanyName(request.getCompanyName());
        donor.setContactPerson(request.getContactPerson());
        donor.setEmail(request.getEmail());
        donor.setMobile(request.getMobile());
        donor.setAddress(request.getAddress());
        donor.setIndustry(request.getIndustry());
        donor.setPreferredCommunication(request.getPreferredCommunication());
        donor.setStatus("ACTIVE");

        return repository.save(donor);
    }

    @Override
    public List<CorporateDonor> getAll() {
        return repository.findAll();
    }

    @Override
    public CorporateDonor getById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Corporate Donor Not Found"));
    }

    @Override
    public CorporateDonor updateDonor(Long id, CorporateDonorRequest request) {

        CorporateDonor donor = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Corporate Donor Not Found"));

        donor.setCompanyName(request.getCompanyName());
        donor.setContactPerson(request.getContactPerson());
        donor.setEmail(request.getEmail());
        donor.setMobile(request.getMobile());
        donor.setAddress(request.getAddress());
        donor.setIndustry(request.getIndustry());
        donor.setPreferredCommunication(request.getPreferredCommunication());

        return repository.save(donor);
    }

    @Override
    public void delete(Long id) {

        CorporateDonor donor = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Corporate Donor Not Found"));

        repository.delete(donor);
    }
}