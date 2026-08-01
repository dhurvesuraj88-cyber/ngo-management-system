package com.ngo.csr.service;

import java.util.List;

import com.ngo.csr.entity.CsrEmployeeVolunteer;

public interface CsrEmployeeVolunteerService {
    CsrEmployeeVolunteer addVolunteer(CsrEmployeeVolunteer volunteer);
    List<CsrEmployeeVolunteer> getAllVolunteers();
    CsrEmployeeVolunteer getVolunteerById(Long id);
    List<CsrEmployeeVolunteer> getVolunteersByPartnerId(Long partnerId);
    List<CsrEmployeeVolunteer> getVolunteersByProjectId(Long projectId);
    CsrEmployeeVolunteer updateVolunteer(Long id, CsrEmployeeVolunteer volunteer);
    void deleteVolunteer(Long id);
}
