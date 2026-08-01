package com.ngo.fundraising.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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

import java.time.LocalDate;

/**
 * QR-code-based payment configuration for a single {@link Campaign}.
 * Backend record-keeping only — no payment gateway is integrated.
 * Owning side of a one-to-one relationship back to {@code Campaign} via
 * the unique {@code campaign_id} foreign key on {@code qr_payment} — a
 * campaign has at most one QR payment configuration, the same
 * one-to-one pattern used by the Event Management module's
 * {@code EventAttendance}/{@code EventRegistration} relationship.
 */
@Getter
@Setter
@ToString(exclude = "campaign")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "qr_payment")
public class QrPayment extends BaseEntity {

    @Column(name = "qr_code_url", length = 500)
    private String qrCodeUrl;

    @Column(name = "payment_provider", length = 100)
    private String paymentProvider;

    @Column(name = "upi_id", length = 100)
    private String upiId;

    @Column(name = "bank_name", length = 150)
    private String bankName;

    @Column(name = "account_name", length = 150)
    private String accountName;

    @Column(name = "qr_active", nullable = false)
    @Builder.Default
    private boolean qrActive = true;

    @Column(name = "generated_date")
    private LocalDate generatedDate;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "campaign_id", nullable = false, unique = true)
    private Campaign campaign;
}
