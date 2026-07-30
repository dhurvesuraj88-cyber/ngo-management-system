package com.ngo.document.entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.ngo.document.enums.PermissionType;
import com.ngo.document.enums.RoleType;
import com.ngo.document.enums.Status;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "document_access_master",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_document_user_permission",
            columnNames = {
                "document_id",
                "user_id",
                "permission"
            }
        )
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentAccess {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "access_id")
    private Integer accessId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "document_id", nullable = false)
    @JsonBackReference
    private DocumentMaster document;

    @Column(name = "user_id", nullable = false)
    private Integer userId;

    @Enumerated(EnumType.STRING)
    @Column(name = "role_name", nullable = false, length = 30)
    private RoleType roleName;

    @Enumerated(EnumType.STRING)
    @Column(name = "permission", nullable = false, length = 30)
    private PermissionType permission;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private Status status = Status.ACTIVE;

    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @Column(name = "updated_date", nullable = false)
    private LocalDateTime updatedDate;

    @PrePersist
    public void onCreate() {

        this.createdDate = LocalDateTime.now();
        this.updatedDate = LocalDateTime.now();

        if (this.status == null) {
            this.status = Status.ACTIVE;
        }
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedDate = LocalDateTime.now();
    }
}