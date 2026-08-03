package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "compliance_docs_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComplianceDoc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String docName;
    private String docType; // 12A Certificate, 80G Approval, FCRA Registration, CSR-1 Filing, Audit Report
    private String registrationNo;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String issuingAuthority; // Income Tax Department, Ministry of Home Affairs, MCA
    private String status; // Valid, Renewal Pending, Expired
}
