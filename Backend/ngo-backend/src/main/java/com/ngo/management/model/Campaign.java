package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "campaigns_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Campaign {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String category; // Education, Healthcare, Disaster Relief, Rural Dev
    private Double targetAmount;
    private Double raisedAmount;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status; // Active, Completed, Draft
    private String description;
    private String image;

    // New Requested Fields
    private String goalStatus; // Goal Tracking progress status
    private Integer donorCount; // Total distinct donors
    private String upiId; // UPI ID for QR payment (e.g. sanwaad@sbi)
    private String qrCodeUrl; // QR Code Image URL
    private String socialShareLinks; // Social Hashtags & Share links
    private String campaignReportSummary; // Campaign Impact Report summary
    private String impactReportUrl; // Downloadable Audit Report PDF URL
}
