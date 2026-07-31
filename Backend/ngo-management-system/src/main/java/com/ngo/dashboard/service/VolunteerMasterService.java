package com.ngo.dashboard.service;

import java.util.List;

import com.ngo.dashboard.entity.VolunteerMaster;

public interface VolunteerMasterService {

    VolunteerMaster saveVolunteer(VolunteerMaster volunteer);

    List<VolunteerMaster> getAllVolunteers();

    VolunteerMaster getVolunteerById(Long id);

    VolunteerMaster updateVolunteer(Long id, VolunteerMaster volunteer);

    void deleteVolunteer(Long id);
}