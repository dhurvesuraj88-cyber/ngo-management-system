package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "csr_corporate_partners_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CsrCorporatePartner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;
    private String cinNumber;
    private String focusArea; // Education, Healthcare, Skill Development, Environment
    private Double committedBudget;
    private LocalDate mouSignDate;
    private String contactPerson;
    private String email;
    private String phone;
    private String status; // Active, Renewal Pending, Completed
}
