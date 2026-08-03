package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "donations_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Donation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String receiptNo;
    private String donorName;
    private String donorEmail;
    private Double amount;
    private String paymentMethod; // UPI, NetBanking, Credit Card, Cash, Cheque
    private String campaignName;
    private LocalDate donationDate;
    private Boolean is80GRequested;
    private String status; // Completed, Pending, Failed

    // New Requested Fields
    private Boolean isAnonymous; // true for Anonymous donation
    private String donationType; // One-Time, Monthly Recurring, Quarterly Recurring, Annual Recurring
    private String certificateNumber; // e.g. CERT-80G-2026-0912
    private String certificateUrl; // Downloadable certificate URL
    private Boolean isCertificateIssued; // Certificate issuance status
}
