package com.ngo.project.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ngo.project.enums.TeamStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "project_team_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectTeam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "assignment_id")
    private Long assignmentId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private ProjectMaster project;

    @Column(name = "member_id", nullable = false)
    private Long memberId;

    @Column(name = "member_role", length = 100)
    private String memberRole;

    @Column(name = "assigned_date")
    private LocalDate assignedDate;

    @Column(name = "relieved_date")
    private LocalDate relievedDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private TeamStatus status;

    @Column(name = "created_date", updatable = false)
    private LocalDateTime createdDate;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;

    @PrePersist
    public void prePersist() {
        createdDate = LocalDateTime.now();
        updatedDate = LocalDateTime.now();

        if (assignedDate == null) {
            assignedDate = LocalDate.now();
        }

        if (status == null) {
            status = TeamStatus.ACTIVE;
        }
    }

    @PreUpdate
    public void preUpdate() {
        updatedDate = LocalDateTime.now();
    }

}