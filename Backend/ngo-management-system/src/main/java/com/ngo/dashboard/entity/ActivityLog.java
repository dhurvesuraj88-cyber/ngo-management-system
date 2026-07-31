package com.ngo.dashboard.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "dashboard_activitylog_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActivityLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "activity_id")
    private Long activityId;

    @Column(name = "user_id")
    private Long userId;

    @NotBlank
    @Column(name = "module_name", nullable = false, length = 100)
    private String moduleName;

    @NotBlank
    @Column(name = "activity", nullable = false, length = 255)
    private String activity;

    @Column(name = "activity_time", nullable = false)
    private LocalDateTime activityTime;

    @Column(name = "ip_address", length = 50)
    private String ipAddress;

    @Column(name = "status", length = 20)
    private String status;

    @PrePersist
    public void prePersist() {
        if (activityTime == null) {
            activityTime = LocalDateTime.now();
        }
    }
}