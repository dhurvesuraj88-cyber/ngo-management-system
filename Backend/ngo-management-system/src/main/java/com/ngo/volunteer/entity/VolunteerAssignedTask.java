package com.ngo.volunteer.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "volunteer_assigned_tasks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerAssignedTask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long taskId;

    // FK -> Volunteer Registration
    @Column(nullable = false)
    private Long volunteerId;

    @Column(nullable = false, length = 200)
    private String taskTitle;

    @Column(columnDefinition = "TEXT")
    private String taskDescription;

    private LocalDate assignedDate;

    private LocalDate dueDate;

    @Column(length = 30)
    private String taskStatus;
    // ASSIGNED, IN_PROGRESS, COMPLETED, CANCELLED

    @Column(length = 20)
    private String priority;
    // HIGH, MEDIUM, LOW

    private Long assignedBy;
    // Employee/Admin ID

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