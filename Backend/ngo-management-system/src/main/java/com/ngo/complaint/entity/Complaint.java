package com.ngo.complaint.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ngo.complaint.enums.ComplaintCategory;
import com.ngo.complaint.enums.ComplaintPriority;
import com.ngo.complaint.enums.ComplaintStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(
    name = "account_complaints_master",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_complaint_ticket", columnNames = "ticket_number")
    },
    indexes = {
        @Index(name = "idx_complaint_cat", columnList = "category"),
        @Index(name = "idx_complaint_priority", columnList = "priority"),
        @Index(name = "idx_complaint_status", columnList = "status"),
        @Index(name = "idx_complaint_created", columnList = "created_date")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Complaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "complaint_id")
    private Long id;

    @NotBlank(message = "Ticket number is required")
    @Column(name = "ticket_number", nullable = false, length = 50)
    private String ticketNumber;

    @Column(name = "complainant_name", length = 150)
    private String complainantName;

    @Column(name = "contact_email", length = 150)
    private String contactEmail;

    @Column(name = "contact_phone", length = 30)
    private String contactPhone;

    @Column(name = "is_anonymous", nullable = false)
    private Boolean isAnonymous;

    @NotNull(message = "Complaint category is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 40)
    private ComplaintCategory category;

    @NotNull(message = "Priority is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "priority", nullable = false, length = 20)
    private ComplaintPriority priority;

    @Column(name = "department", length = 100)
    private String department;

    @NotBlank(message = "Subject is required")
    @Column(name = "subject", nullable = false, length = 200)
    private String subject;

    @NotBlank(message = "Description is required")
    @Column(name = "description", nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "attachment_url", length = 255)
    private String attachmentUrl;

    @Column(name = "assigned_to", length = 150)
    private String assignedTo;

    @NotNull(message = "Status is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    private ComplaintStatus status;

    @Column(name = "target_resolution_date")
    private LocalDate targetResolutionDate;

    @Column(name = "resolution_summary", columnDefinition = "TEXT")
    private String resolutionSummary;

    @Column(name = "resolution_date")
    private LocalDateTime resolutionDate;

    @Column(name = "satisfaction_rating")
    private Integer satisfactionRating;

    @Column(name = "feedback_comments", columnDefinition = "TEXT")
    private String feedbackComments;

    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @Column(name = "updated_date", nullable = false)
    private LocalDateTime updatedDate;

    @PrePersist
    public void onCreate() {
        this.createdDate = LocalDateTime.now();
        this.updatedDate = LocalDateTime.now();
        if (this.isAnonymous == null) this.isAnonymous = false;
        if (this.status == null) this.status = ComplaintStatus.PENDING;
        if (this.priority == null) this.priority = ComplaintPriority.MEDIUM;
        if (this.isAnonymous) {
            this.complainantName = "Anonymous Complainant";
            this.contactEmail = "N/A";
            this.contactPhone = "N/A";
        }
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedDate = LocalDateTime.now();
    }
}
