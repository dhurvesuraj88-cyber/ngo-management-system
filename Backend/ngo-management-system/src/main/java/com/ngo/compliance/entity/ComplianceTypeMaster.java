package com.ngo.compliance.entity;

import com.ngo.compliance.entity.enums.ActiveStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "compliance_type_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplianceTypeMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "compliance_type_id")
    private Long complianceTypeId;

    @Column(name = "compliance_code", nullable = false, unique = true, length = 50)
    private String complianceCode;

    @Column(name = "compliance_name", nullable = false, length = 150)
    private String complianceName;

    @Column(name = "compliance_category", nullable = false, length = 100)
    private String complianceCategory;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "mandatory_flag")
    @Builder.Default
    private Boolean mandatoryFlag = true;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    @Builder.Default
    private ActiveStatus status = ActiveStatus.ACTIVE;

    @Column(name = "created_by", length = 100)
    private String createdBy;

    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;

    @PrePersist
    protected void onCreate() {
        this.createdDate = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedDate = LocalDateTime.now();
    }
}
