package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "csr_projects_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CsrProject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String projectName;
    private String corporatePartner;
    private String location;
    private Double sanctionedBudget;
    private Double disbursedAmount;
    private Integer targetBeneficiaries;
    private Integer reachedBeneficiaries;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status; // In Progress, Completed, Planning
}
