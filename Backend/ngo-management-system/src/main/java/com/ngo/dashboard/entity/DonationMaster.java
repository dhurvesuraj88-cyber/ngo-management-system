package com.ngo.dashboard.entity;

import java.math.BigDecimal;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ngo.dashboard.enums.DonationStatus;
import com.ngo.project.entity.ProjectMaster;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "dashboard_donation_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DonationMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "donation_id")
    private Long donationId;

   

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id")
    private ProjectMaster project;
    
    @Column(name = "donor_id")
    private Long donorId;

    @Column(name = "donation_type", length = 50)
    private String donationType;

    @Column(name = "amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(name = "payment_mode", length = 50)
    private String paymentMode;

    @Column(name = "transaction_id", unique = true, length = 100)
    private String transactionId;

    @Column(name = "donation_date")
    private LocalDate donationDate;

    @Column(name = "receipt_no", length = 50)
    private String receiptNo;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20)
    private DonationStatus status;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @PrePersist
    public void prePersist() {
        this.createdDate = LocalDateTime.now();
    }
}