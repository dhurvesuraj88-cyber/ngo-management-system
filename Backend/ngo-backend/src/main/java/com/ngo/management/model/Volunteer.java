package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "volunteers_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Volunteer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private String skills; // Teaching, Medical, Logistics, IT
    private String availability; // Weekends, Full-Time, Remote
    private Integer hoursContributed;
    private String assignedProject;
    private String status; // Active, On Leave, Completed
    private LocalDate joinedDate;

    // New Requested Fields
    private String performance; // Dropdown: Excellent, Good, Average, Poor
    private String certificateNumber; // e.g. VOL-CERT-2026-0912
    private String certificateUrl; // Downloadable certificate PDF URL
    private Boolean isCertificateIssued; // Certificate issuance status
}
