package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "complaints_feedback_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComplaintRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ticketNumber;
    private String recordType; // Complaint, Suggestion
    private String complainantName;
    private String contactEmail;
    private String contactPhone;
    private String category; // Service Delivery, Financial Transparency, Staff Conduct, Facility & Infrastructure, General
    private String priority; // High, Medium, Low, Critical
    private String subject;
    @Column(length = 2000)
    private String description;
    private LocalDate logDate;
    private String assignedTo; // Handler Officer Name
    private String resolutionNotes;
    private LocalDate resolutionDate;
    private Integer turnaroundDays;
    private Integer satisfactionRating; // 1 to 5 Stars
    private String status; // Pending, Under Investigation, Resolved, Closed
}
