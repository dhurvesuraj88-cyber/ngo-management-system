package com.ngo.volunteer.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.volunteer.entity.VolunteerSkill;

@Repository
public interface VolunteerSkillRepository extends JpaRepository<VolunteerSkill, Long> {

    // Get all skills of a volunteer
    List<VolunteerSkill> findByVolunteerId(Long volunteerId);

    // Find skills by skill name
    List<VolunteerSkill> findBySkillName(String skillName);

    // Check duplicate skill for a volunteer
    VolunteerSkill findByVolunteerIdAndSkillName(Long volunteerId, String skillName);

}