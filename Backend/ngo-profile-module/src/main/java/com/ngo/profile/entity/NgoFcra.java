package com.ngo.profile.entity;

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
 * Foreign Contribution (Regulation) Act registration details of an
 * NGO, including the designated FCRA bank account required by law to
 * receive foreign contributions. Holds a one-to-one, owning
 * relationship back to {@link Ngo} via the {@code ngo_id} foreign key
 * on {@code ngo_fcra}.
 */
@Getter
@Setter
@ToString(exclude = "ngo")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "ngo_fcra")
public class NgoFcra extends BaseEntity {

    @Column(name = "has_fcra", nullable = false)
    @Builder.Default
    private boolean hasFcra = false;

    @Column(name = "fcra_number", unique = true, length = 50)
    private String fcraNumber;

    @Column(name = "registration_date")
    private LocalDate registrationDate;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @Column(name = "designated_bank", length = 255)
    private String designatedBank;

    @Column(name = "branch_name", length = 255)
    private String branchName;

    @Column(name = "account_number", length = 50)
    private String accountNumber;

    @Column(name = "swift_code", length = 20)
    private String swiftCode;

    /**
     * Storage path/URL of the scanned FCRA registration certificate.
     */
    @Column(name = "certificate", length = 500)
    private String certificate;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ngo_id", nullable = false, unique = true)
    private Ngo ngo;
}
