package com.ngo.csr.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ngo.csr.enums.ProjectStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "csr_project_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CsrProject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "csr_project_id")
    private Long csrProjectId;

    @Column(name = "project_id")
    private Long projectId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "csr_partner_id")
    private CsrPartnerMaster csrPartner;

    @Column(name = "project_name", length = 200, nullable = false)
    private String projectName;

    @Column(name = "objective", columnDefinition = "TEXT")
    private String objective;

    @Column(name = "sanctioned_amount", precision = 15, scale = 2)
    private BigDecimal sanctionedAmount;

    @Column(name = "released_amount", precision = 15, scale = 2)
    private BigDecimal releasedAmount;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "project_status")
    private ProjectStatus projectStatus;

    @Column(name = "beneficiaries_target")
    private Integer beneficiariesTarget;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        if (projectStatus == null) {
            projectStatus = ProjectStatus.PLANNING;
        }
        if (releasedAmount == null) {
            releasedAmount = BigDecimal.ZERO;
        }
        if (sanctionedAmount == null) {
            sanctionedAmount = BigDecimal.ZERO;
        }
    }
}
