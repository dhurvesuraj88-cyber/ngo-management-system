package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "beneficiaries_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Beneficiary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Integer age;
    private String gender;
    private String category; // Education, Healthcare, Nutrition, Shelter
    private String location;
    private String aadhaarMasked;
    private String familyDetails;
    private String supportProvided;
    private String status; // Active, Completed, Onboarding
    private LocalDate registeredDate;

    // New Requested Fields
    private String aadhaarNo; // Aadhaar card details
    private String panNumber; // PAN card details
    private String educationDetails; // Schooling & academic qualifications
    private String financialStatus; // BPL Card & income status
    private String caseHistory; // Detailed intake case history
    private String supportHistory; // Past relief & support history
    private String healthInformation; // Comprehensive health & medical info
}
