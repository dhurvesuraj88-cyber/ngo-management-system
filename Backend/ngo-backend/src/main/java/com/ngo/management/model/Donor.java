package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "donors_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Donor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private String type; // Individual, Corporate, Foundation
    private String panNumber;
    private Double totalDonated;
    private Integer donationCount;
    private String status; // Active, Inactive
    private LocalDate joinedDate;
    private String city;

    // 5 New Required Fields
    private String donorHistory; // Comprehensive contribution history
    private String donorFrequency; // Monthly, Quarterly, Annually, One-Time
    private String communicationLogs; // Preferred channels & interaction log
    private LocalDate birthdayDate; // Birthday reminder date
    private LocalDate anniversaryDate; // Anniversary reminder date
    private String donorSegment; // Platinum VIP, HNI Corporate, Regular Supporter, Grassroots
}
