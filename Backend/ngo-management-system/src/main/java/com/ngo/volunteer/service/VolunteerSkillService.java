package com.ngo.volunteer.service;

import java.util.List;

import com.ngo.volunteer.dto.request.VolunteerSkillRequest;
import com.ngo.volunteer.dto.response.VolunteerSkillResponse;




public interface VolunteerSkillService {

    VolunteerSkillResponse createVolunteerSkill(
            VolunteerSkillRequest request);

    VolunteerSkillResponse getVolunteerSkillById(
            Long skillId);

    List<VolunteerSkillResponse> getAllVolunteerSkills();

    List<VolunteerSkillResponse> getSkillsByVolunteerId(
            Long volunteerId);

    VolunteerSkillResponse updateVolunteerSkill(
            Long skillId,
            VolunteerSkillRequest request);

    void deleteVolunteerSkill(Long skillId);

}