package com.ngo.employeemanagement.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "employee_id_cards")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeIdCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCardId;

    private Long employeeId;

    @Column(nullable = false, unique = true)
    private String cardNumber;

    @Column(nullable = false, unique = true)
    private String employeeCode;

    private String employeeName;

    private String department;

    private String designation;

    private LocalDate issueDate;

    private LocalDate expiryDate;

    @Enumerated(EnumType.STRING)
    private IdCardStatus status;

    @Column(length = 500)
    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();

        if (status == null) {
            status = IdCardStatus.ACTIVE;
        }
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}