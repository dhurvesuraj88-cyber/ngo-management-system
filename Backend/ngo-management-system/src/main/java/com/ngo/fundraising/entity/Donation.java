package com.ngo.fundraising.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ngo.fundraising.entity.enums.PaymentMethod;
import com.ngo.fundraising.entity.enums.PaymentStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * A single donation made toward a {@link Campaign}. Owning ("many")
 * side of a many-to-one relationship back to {@code Campaign} via the
 * {@code campaign_id} foreign key on {@code donation}.
 */
@Getter
@Setter
@ToString(exclude = "campaign")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "donation",
        indexes = {
                @Index(name = "idx_donation_campaign", columnList = "campaign_id"),
                @Index(name = "idx_donation_payment_status", columnList = "payment_status"),
                @Index(name = "idx_donation_transaction_id", columnList = "transaction_id")
        })
public class Donation extends BaseEntity {

    @Column(name = "donor_name", nullable = false, length = 150)
    private String donorName;

    @Column(name = "donor_email", length = 150)
    private String donorEmail;

    @Column(name = "donor_phone", length = 15)
    private String donorPhone;

    @Column(name = "amount", nullable = false, precision = 14, scale = 2)
    private BigDecimal amount;

    @Column(name = "currency", nullable = false, length = 3)
    @Builder.Default
    private String currency = "INR";

    @Column(name = "donation_date")
    private LocalDate donationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method", nullable = false, length = 20)
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false, length = 20)
    @Builder.Default
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    @Column(name = "transaction_id", length = 100)
    private String transactionId;

    @Column(name = "anonymous_donation", nullable = false)
    @Builder.Default
    private boolean anonymousDonation = false;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "campaign_id", nullable = false)
    private Campaign campaign;
}
