package com.ngo.volunteer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerSkillResponse {

    private Long skillId;

    private Long volunteerId;

    private String skillName;

    private String proficiencyLevel;

    private String experience;

    private String certified;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}