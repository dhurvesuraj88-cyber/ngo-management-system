package com.ngo.dashboard.serviceIMPL;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.dashboard.entity.VolunteerMaster;
import com.ngo.dashboard.repository.VolunteerMasterRepository;
import com.ngo.dashboard.service.VolunteerMasterService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VolunteerMasterServiceImpl implements VolunteerMasterService {

    private final VolunteerMasterRepository repository;

    @Override
    public VolunteerMaster saveVolunteer(VolunteerMaster volunteer) {

        if (repository.existsByVolunteerCode(volunteer.getVolunteerCode())) {
            throw new RuntimeException("Volunteer Code already exists.");
        }

        return repository.save(volunteer);
    }

    @Override
    public List<VolunteerMaster> getAllVolunteers() {
        return repository.findAll();
    }

    @Override
    public VolunteerMaster getVolunteerById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Volunteer not found with id : " + id));
    }

    @Override
    public VolunteerMaster updateVolunteer(Long id, VolunteerMaster volunteer) {

        VolunteerMaster existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Volunteer not found with id : " + id));

        existing.setVolunteerCode(volunteer.getVolunteerCode());
        existing.setFullName(volunteer.getFullName());
        existing.setEmail(volunteer.getEmail());
        existing.setMobile(volunteer.getMobile());
        existing.setJoiningDate(volunteer.getJoiningDate());
        existing.setSkills(volunteer.getSkills());
        existing.setStatus(volunteer.getStatus());

        return repository.save(existing);
    }

    @Override
    public void deleteVolunteer(Long id) {

        VolunteerMaster existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Volunteer not found with id : " + id));

        repository.delete(existing);
    }
}