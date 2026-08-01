package com.ngo.csr.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "csr_employee_volunteer_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CsrEmployeeVolunteer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "volunteer_id")
    private Long volunteerId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "csr_partner_id")
    private CsrPartnerMaster csrPartner;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "csr_project_id")
    private CsrProject csrProject;

    @Column(name = "employee_name", length = 150, nullable = false)
    private String employeeName;

    @Column(name = "employee_id", length = 50)
    private String employeeId;

    @Column(name = "department", length = 100)
    private String department;

    @Column(name = "email", length = 150)
    private String email;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "volunteer_date")
    private LocalDate volunteerDate;

    @Column(name = "hours_contributed", precision = 5, scale = 2)
    private BigDecimal hoursContributed;

    @Column(name = "activity", length = 200)
    private String activity;

    @Column(name = "certificate_issued")
    private Boolean certificateIssued;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    @PrePersist
    public void prePersist() {
        if (volunteerDate == null) {
            volunteerDate = LocalDate.now();
        }
        if (certificateIssued == null) {
            certificateIssued = false;
        }
    }
}
