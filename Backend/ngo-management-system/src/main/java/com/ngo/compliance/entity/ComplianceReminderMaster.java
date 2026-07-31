package com.ngo.compliance.entity;

import com.ngo.compliance.entity.enums.ReminderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "compliance_reminder_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplianceReminderMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reminder_id")
    private Long reminderId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "compliance_id", nullable = false)
    private ComplianceMaster compliance;

    @Column(name = "reminder_days", nullable = false)
    private Integer reminderDays;

    @Column(name = "reminder_date", nullable = false)
    private LocalDate reminderDate;

    @Column(name = "notification_type", length = 50)
    @Builder.Default
    private String notificationType = "SYSTEM";

    @Enumerated(EnumType.STRING)
    @Column(name = "reminder_status", nullable = false)
    @Builder.Default
    private ReminderStatus reminderStatus = ReminderStatus.PENDING;

    @Column(name = "sent_to", length = 150)
    private String sentTo;

    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @PrePersist
    protected void onCreate() {
        this.createdDate = LocalDateTime.now();
    }
}
