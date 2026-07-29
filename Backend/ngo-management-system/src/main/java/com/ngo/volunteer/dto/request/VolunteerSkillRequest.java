package com.ngo.volunteer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerSkillRequest {

    private Long volunteerId;

    private String skillName;

    private String proficiencyLevel;
    // Beginner, Intermediate, Advanced, Expert

    private String experience;
    // Example: 2 Years

    private String certified;
    // YES / NO

    private String remarks;

}