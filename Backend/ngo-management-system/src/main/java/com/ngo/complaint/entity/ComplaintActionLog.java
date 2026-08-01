package com.ngo.complaint.entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ngo.complaint.enums.ComplaintStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "account_complaint_action_logs",
    indexes = {
        @Index(name = "idx_action_log_complaint", columnList = "complaint_id")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplaintActionLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "action_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "complaint_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Complaint complaint;

    @Column(name = "performed_by", length = 150)
    private String performedBy;

    @Enumerated(EnumType.STRING)
    @Column(name = "previous_status", length = 30)
    private ComplaintStatus previousStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "new_status", length = 30)
    private ComplaintStatus newStatus;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "log_timestamp", nullable = false)
    private LocalDateTime logTimestamp;

    @PrePersist
    public void onCreate() {
        if (this.logTimestamp == null) {
            this.logTimestamp = LocalDateTime.now();
        }
    }
}
