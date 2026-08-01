package com.ngo.donation.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ngo.profile.entity.BaseEntity;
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
import java.time.LocalDateTime;

/**
 * The standard donation receipt generated for a {@link Donation}.
 * Holds a one-to-one, owning relationship back to {@link Donation} via
 * the {@code donation_id} foreign key on {@code donation_receipt}.
 */
@Getter
@Setter
@ToString(exclude = "donation")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "donation_receipt")
public class DonationReceipt extends BaseEntity {

    @Column(name = "receipt_number", nullable = false, unique = true, length = 50)
    private String receiptNumber;

    @Column(name = "issue_date", nullable = false)
    private LocalDate issueDate;

    /**
     * Storage path of the generated PDF, as produced by the receipt
     * generation service.
     */
    @Column(name = "file_path", length = 500)
    private String filePath;

    @Column(name = "emailed_at")
    private LocalDateTime emailedAt;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "donation_id", nullable = false, unique = true)
    private Donation donation;
}
