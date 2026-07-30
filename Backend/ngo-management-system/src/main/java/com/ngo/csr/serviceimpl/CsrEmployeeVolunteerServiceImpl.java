package com.ngo.csr.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.csr.entity.CsrEmployeeVolunteer;
import com.ngo.csr.repository.CsrEmployeeVolunteerRepository;
import com.ngo.csr.service.CsrEmployeeVolunteerService;

@Service
public class CsrEmployeeVolunteerServiceImpl implements CsrEmployeeVolunteerService {

    private final CsrEmployeeVolunteerRepository repository;

    public CsrEmployeeVolunteerServiceImpl(CsrEmployeeVolunteerRepository repository) {
        this.repository = repository;
    }

    @Override
    public CsrEmployeeVolunteer addVolunteer(CsrEmployeeVolunteer volunteer) {
        return repository.save(volunteer);
    }

    @Override
    public List<CsrEmployeeVolunteer> getAllVolunteers() {
        return repository.findAll();
    }

    @Override
    public CsrEmployeeVolunteer getVolunteerById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("CSR Employee Volunteer record not found with id: " + id));
    }

    @Override
    public List<CsrEmployeeVolunteer> getVolunteersByPartnerId(Long partnerId) {
        return repository.findByCsrPartner_CsrPartnerId(partnerId);
    }

    @Override
    public List<CsrEmployeeVolunteer> getVolunteersByProjectId(Long projectId) {
        return repository.findByCsrProject_CsrProjectId(projectId);
    }

    @Override
    public CsrEmployeeVolunteer updateVolunteer(Long id, CsrEmployeeVolunteer volunteer) {
        CsrEmployeeVolunteer existing = getVolunteerById(id);
        existing.setEmployeeName(volunteer.getEmployeeName());
        existing.setEmployeeId(volunteer.getEmployeeId());
        existing.setDepartment(volunteer.getDepartment());
        existing.setEmail(volunteer.getEmail());
        existing.setPhone(volunteer.getPhone());
        existing.setVolunteerDate(volunteer.getVolunteerDate());
        existing.setHoursContributed(volunteer.getHoursContributed());
        existing.setActivity(volunteer.getActivity());
        existing.setCertificateIssued(volunteer.getCertificateIssued());
        existing.setRemarks(volunteer.getRemarks());
        if (volunteer.getCsrPartner() != null) {
            existing.setCsrPartner(volunteer.getCsrPartner());
        }
        if (volunteer.getCsrProject() != null) {
            existing.setCsrProject(volunteer.getCsrProject());
        }
        return repository.save(existing);
    }

    @Override
    public void deleteVolunteer(Long id) {
        repository.deleteById(id);
    }
}
