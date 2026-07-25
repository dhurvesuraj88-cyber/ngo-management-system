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
 * 12A and 80G tax-exemption registration details of an NGO. Holds a
 * one-to-one, owning relationship back to {@link Ngo} via the
 * {@code ngo_id} foreign key on {@code ngo_tax_exemption}.
 *
 * <p>12A and 80G are independent registrations an NGO may hold at
 * different times (80G typically follows 12A but is not guaranteed to
 * be obtained simultaneously), so both sets of fields are nullable
 * rather than mutually required.</p>
 */
@Getter
@Setter
@ToString(exclude = "ngo")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "ngo_tax_exemption")
public class NgoTaxExemption extends BaseEntity {

    @Column(name = "registration_12a", unique = true, length = 100)
    private String registration12A;

    @Column(name = "registration_date_12a")
    private LocalDate registrationDate12A;

    @Column(name = "expiry_date_12a")
    private LocalDate expiryDate12A;

    /**
     * Storage path/URL of the scanned 12A certificate.
     */
    @Column(name = "certificate_12a", length = 500)
    private String certificate12A;

    @Column(name = "registration_80g", unique = true, length = 100)
    private String registration80G;

    @Column(name = "registration_date_80g")
    private LocalDate registrationDate80G;

    @Column(name = "expiry_date_80g")
    private LocalDate expiryDate80G;

    /**
     * Storage path/URL of the scanned 80G certificate.
     */
    @Column(name = "certificate_80g", length = 500)
    private String certificate80G;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ngo_id", nullable = false, unique = true)
    private Ngo ngo;
}
