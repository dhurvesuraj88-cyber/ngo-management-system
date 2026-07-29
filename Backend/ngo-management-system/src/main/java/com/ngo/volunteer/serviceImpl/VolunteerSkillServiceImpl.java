package com.ngo.volunteer.serviceImpl;



import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.volunteer.dto.request.VolunteerSkillRequest;
import com.ngo.volunteer.dto.response.VolunteerSkillResponse;
import com.ngo.volunteer.entity.VolunteerSkill;
import com.ngo.volunteer.repository.VolunteerSkillRepository;
import com.ngo.volunteer.service.VolunteerSkillService;

@Service
public class VolunteerSkillServiceImpl implements VolunteerSkillService {

    private final VolunteerSkillRepository repository;

    public VolunteerSkillServiceImpl(VolunteerSkillRepository repository) {
        this.repository = repository;
    }

    @Override
    public VolunteerSkillResponse createVolunteerSkill(
            VolunteerSkillRequest request) {

        VolunteerSkill skill = new VolunteerSkill();

        skill.setVolunteerId(request.getVolunteerId());
        skill.setSkillName(request.getSkillName());
        skill.setProficiencyLevel(request.getProficiencyLevel());
        skill.setExperience(request.getExperience());
        skill.setCertified(request.getCertified());
        skill.setRemarks(request.getRemarks());

        VolunteerSkill saved = repository.save(skill);

        return mapToResponse(saved);
    }

    @Override
    public VolunteerSkillResponse getVolunteerSkillById(Long skillId) {

        VolunteerSkill skill = repository.findById(skillId)
                .orElseThrow(() ->
                        new RuntimeException("Volunteer Skill Not Found"));

        return mapToResponse(skill);
    }

    @Override
    public List<VolunteerSkillResponse> getAllVolunteerSkills() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<VolunteerSkillResponse> getSkillsByVolunteerId(
            Long volunteerId) {

        return repository.findByVolunteerId(volunteerId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VolunteerSkillResponse updateVolunteerSkill(
            Long skillId,
            VolunteerSkillRequest request) {

        VolunteerSkill skill = repository.findById(skillId)
                .orElseThrow(() ->
                        new RuntimeException("Volunteer Skill Not Found"));

        skill.setVolunteerId(request.getVolunteerId());
        skill.setSkillName(request.getSkillName());
        skill.setProficiencyLevel(request.getProficiencyLevel());
        skill.setExperience(request.getExperience());
        skill.setCertified(request.getCertified());
        skill.setRemarks(request.getRemarks());

        VolunteerSkill updated = repository.save(skill);

        return mapToResponse(updated);
    }

    @Override
    public void deleteVolunteerSkill(Long skillId) {

        repository.deleteById(skillId);
    }

    private VolunteerSkillResponse mapToResponse(
            VolunteerSkill skill) {

        VolunteerSkillResponse response =
                new VolunteerSkillResponse();

        response.setSkillId(skill.getSkillId());
        response.setVolunteerId(skill.getVolunteerId());
        response.setSkillName(skill.getSkillName());
        response.setProficiencyLevel(skill.getProficiencyLevel());
        response.setExperience(skill.getExperience());
        response.setCertified(skill.getCertified());
        response.setRemarks(skill.getRemarks());
        response.setCreatedAt(skill.getCreatedAt());
        response.setUpdatedAt(skill.getUpdatedAt());

        return response;
    }

}