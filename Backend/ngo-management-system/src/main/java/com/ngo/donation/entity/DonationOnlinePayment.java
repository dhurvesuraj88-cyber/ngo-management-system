package com.ngo.donation.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ngo.donation.entity.enums.DonationMode;
import com.ngo.donation.entity.enums.DonationStatus;
import com.ngo.profile.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

/**
 * Payment-gateway details for an online {@link Donation} (Razorpay, or
 * Stripe as an optional secondary gateway). Holds a one-to-one, owning
 * relationship back to {@link Donation} via the {@code donation_id}
 * foreign key on {@code donation_online_payment}, following the same
 * child-table pattern as {@code NgoRegistration} on {@code Ngo}.
 */
@Getter
@Setter
@ToString(exclude = "donation")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "donation_online_payment")
public class DonationOnlinePayment extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "gateway", nullable = false, length = 20)
    private DonationMode gateway;

    /**
     * Order/intent identifier created on the gateway before payment is
     * attempted (Razorpay {@code order_id}, Stripe {@code PaymentIntent} id).
     */
    @Column(name = "gateway_order_id", length = 100)
    private String gatewayOrderId;

    /**
     * Identifier the gateway assigns to the completed payment attempt
     * (Razorpay {@code payment_id}, Stripe {@code charge_id}). Distinct
     * from {@code gatewayOrderId} since a single order can have multiple
     * payment attempts.
     */
    @Column(name = "transaction_id", length = 100)
    private String transactionId;

    /**
     * Signature returned with the gateway callback/webhook, retained so
     * a payment's authenticity can be re-verified after the fact if
     * needed.
     */
    @Column(name = "gateway_reference", length = 255)
    private String gatewayReference;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false, length = 20)
    @Builder.Default
    private DonationStatus paymentStatus = DonationStatus.PENDING;

    @Column(name = "payment_date")
    private LocalDateTime paymentDate;

    /**
     * Gateway's own failure/decline reason, surfaced as-is for support
     * and reconciliation purposes when {@code paymentStatus == FAILED}.
     */
    @Column(name = "failure_reason", length = 500)
    private String failureReason;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "donation_id", nullable = false, unique = true)
    private Donation donation;
}
