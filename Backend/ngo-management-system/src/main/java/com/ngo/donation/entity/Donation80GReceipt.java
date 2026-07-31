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
 * The statutory 80G tax-exemption receipt generated for a
 * {@link Donation}. Holds a one-to-one, owning relationship back to
 * {@link Donation} via the {@code donation_id} foreign key on
 * {@code donation_80g_receipt}.
 *
 * <p>Donor and organization PAN, and the organization's 80G
 * registration number, are captured on the receipt itself (rather than
 * only looked up live from {@code Donation}/{@code NgoTaxExemption} at
 * render time) so a previously issued receipt's content never silently
 * changes if those records are edited later.</p>
 */
@Getter
@Setter
@ToString(exclude = "donation")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "donation_80g_receipt")
public class Donation80GReceipt extends BaseEntity {

    @Column(name = "receipt_number", nullable = false, unique = true, length = 50)
    private String receiptNumber;

    @Column(name = "donor_pan", length = 10)
    private String donorPan;

    @Column(name = "organization_pan", length = 10)
    private String organizationPan;

    @Column(name = "registration_80g_number", length = 100)
    private String registration80GNumber;

    @Column(name = "issue_date", nullable = false)
    private LocalDate issueDate;

    @Column(name = "file_path", length = 500)
    private String filePath;

    @Column(name = "emailed_at")
    private LocalDateTime emailedAt;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "donation_id", nullable = false, unique = true)
    private Donation donation;
}
