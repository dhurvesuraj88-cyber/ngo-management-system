package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "events_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 1. Event Planning
    private String title; // Event Title
    private String eventType; // Fundraiser, Medical Camp, Workshop, Awareness Drive
    private LocalDate eventDate; // Event Scheduled Date
    private String location; // Venue Location
    private String organizer; // Event Organizer / Lead
    private String status; // Planning, Invitation Sent, Ongoing, Completed

    // 2. Invitation Management
    private Integer invitationCount; // Total Invitations Sent
    private String invitationLink; // Invitation Card PDF URL
    private String invitationStatus; // Dispatched, Pending, Sent

    // 3. Registration Tracking
    private Integer registeredCount; // Registered Attendees
    private Integer maxCapacity; // Maximum Venue Capacity
    private Double registrationFee; // Per Attendee Fee (0 if Free)

    // 4. Attendance Tracking
    private Integer attendedCount; // Actual Attendees Present
    private Integer attendancePercentage; // Calculated Attendance % (0 - 100%)

    // 5. Feedback Management
    private String feedbackRating; // Dropdown: Excellent, Good, Average, Needs Improvement
    private String feedbackSummary; // Summary of attendee feedback

    // 6. Expense Tracking
    private Double allocatedBudget; // Approved Budget Amount (₹)
    private Double actualExpense; // Actual Spent Amount (₹)
    private String expenseCategory; // Main Expense Breakdown (Catering, AV, Stage)
}
