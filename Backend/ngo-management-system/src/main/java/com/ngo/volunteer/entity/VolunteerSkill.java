package com.ngo.volunteer.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "volunteer_skills")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long skillId;

    // Foreign Key to Volunteer
    @Column(nullable = false)
    private Long volunteerId;

    @Column(nullable = false, length = 100)
    private String skillName;
    // Example: Teaching, Medical, IT, Event Management

    @Column(length = 50)
    private String proficiencyLevel;
    // Beginner, Intermediate, Advanced, Expert

    @Column(length = 100)
    private String experience;
    // Example: 2 Years, 5 Years

    @Column(length = 10)
    private String certified;
    // YES / NO

    @Column(columnDefinition = "TEXT")
    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}