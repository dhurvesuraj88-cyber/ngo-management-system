package com.ngo.volunteer.controller;
 


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ngo.volunteer.dto.request.VolunteerSkillRequest;
import com.ngo.volunteer.dto.response.VolunteerSkillResponse;
import com.ngo.volunteer.service.VolunteerSkillService;

@RestController
@RequestMapping("/api/volunteer-skills")
public class VolunteerSkillController {

    private final VolunteerSkillService service;

    public VolunteerSkillController(
            VolunteerSkillService service) {

        this.service = service;
    }


    // Create Volunteer Skill
    @PostMapping
    public ResponseEntity<VolunteerSkillResponse> createVolunteerSkill(
            @RequestBody VolunteerSkillRequest request) {

        return ResponseEntity.ok(
                service.createVolunteerSkill(request));
    }


    // Get Skill By Id
    @GetMapping("/{skillId}")
    public ResponseEntity<VolunteerSkillResponse> getVolunteerSkillById(
            @PathVariable Long skillId) {

        return ResponseEntity.ok(
                service.getVolunteerSkillById(skillId));
    }


    // Get All Skills
    @GetMapping
    public ResponseEntity<List<VolunteerSkillResponse>> getAllVolunteerSkills() {

        return ResponseEntity.ok(
                service.getAllVolunteerSkills());
    }


    // Get Skills By Volunteer Id
    @GetMapping("/volunteer/{volunteerId}")
    public ResponseEntity<List<VolunteerSkillResponse>> getSkillsByVolunteerId(
            @PathVariable Long volunteerId) {

        return ResponseEntity.ok(
                service.getSkillsByVolunteerId(volunteerId));
    }


    // Update Skill
    @PutMapping("/{skillId}")
    public ResponseEntity<VolunteerSkillResponse> updateVolunteerSkill(
            @PathVariable Long skillId,
            @RequestBody VolunteerSkillRequest request) {

        return ResponseEntity.ok(
                service.updateVolunteerSkill(skillId, request));
    }


    // Delete Skill
    @DeleteMapping("/{skillId}")
    public ResponseEntity<String> deleteVolunteerSkill(
            @PathVariable Long skillId) {

        service.deleteVolunteerSkill(skillId);

        return ResponseEntity.ok(
                "Volunteer Skill Deleted Successfully");
    }

}