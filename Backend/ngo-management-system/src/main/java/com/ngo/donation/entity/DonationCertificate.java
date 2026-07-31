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
 * An appreciation certificate generated for a {@link Donation}. Holds a
 * one-to-one, owning relationship back to {@link Donation} via the
 * {@code donation_id} foreign key on {@code donation_certificate}.
 */
@Getter
@Setter
@ToString(exclude = "donation")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "donation_certificate")
public class DonationCertificate extends BaseEntity {

    @Column(name = "certificate_number", nullable = false, unique = true, length = 50)
    private String certificateNumber;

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
