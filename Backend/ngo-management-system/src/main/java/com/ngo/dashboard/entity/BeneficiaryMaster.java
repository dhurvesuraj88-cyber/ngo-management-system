package com.ngo.dashboard.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ngo.dashboard.enums.BeneficiaryStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "dashboard_beneficiary_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BeneficiaryMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "beneficiary_id")
    private Long beneficiaryId;

    @NotBlank
    @Column(name = "beneficiary_code", nullable = false, unique = true, length = 30)
    private String beneficiaryCode;

    @NotBlank
    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;

    @Column(name = "gender", length = 20)
    private String gender;

    @Column(name = "dob")
    private LocalDate dob;

    @Column(name = "mobile", length = 15)
    private String mobile;

    @Column(name = "address", length = 250)
    private String address;

    @Column(name = "project_id")
    private Long projectId;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private BeneficiaryStatus status = BeneficiaryStatus.ACTIVE;

    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @PrePersist
    public void prePersist() {
        if (createdDate == null) {
            createdDate = LocalDateTime.now();
        }

        if (status == null) {
            status = BeneficiaryStatus.ACTIVE;
        }
    }
}