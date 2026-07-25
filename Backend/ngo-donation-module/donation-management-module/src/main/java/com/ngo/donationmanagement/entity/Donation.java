package com.ngo.donationmanagement.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.ngo.donationmanagement.enums.DonationStatus;
import com.ngo.donationmanagement.enums.DonationType;
import com.ngo.profile.entity.BaseEntity;
import com.ngo.profile.entity.NgoProfile;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "donation")
public class Donation extends BaseEntity {

    @Column(name = "donation_code", nullable = false, unique = true, length = 30)
    private String donationCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ngo_id", nullable = false)
    private NgoProfile ngoProfile;

    @Column(name = "donor_id", nullable = false)
    private Long donorId;

    @Enumerated(EnumType.STRING)
    @Column(name = "donation_type", nullable = false)
    private DonationType donationType;

    @Column(name = "amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(name = "purpose", length = 255)
    private String purpose;

    @Column(name = "anonymous", nullable = false)
    private Boolean anonymous = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private DonationStatus status;

    @Column(name = "donation_date", nullable = false)
    private LocalDateTime donationDate;

    @Column(name = "remarks", length = 500)
    private String remarks;

    @OneToOne(mappedBy = "donation",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY)
    private PaymentDetails paymentDetails;

    @OneToOne(mappedBy = "donation",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY)
    private RecurringDonation recurringDonation;
}