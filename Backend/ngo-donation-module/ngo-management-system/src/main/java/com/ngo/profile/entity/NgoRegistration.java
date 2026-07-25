package com.ngo.profile.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ngo.profile.entity.enums.RegistrationType;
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

import java.time.LocalDate;

/**
 * Statutory registration details of an NGO (trust deed, society
 * registration, or Section 8 incorporation). Holds a one-to-one,
 * owning relationship back to {@link Ngo} via the {@code ngo_id}
 * foreign key on {@code ngo_registration}.
 */
@Getter
@Setter
@ToString(exclude = "ngo")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "ngo_registration")
public class NgoRegistration extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "registration_type", nullable = false, length = 30)
    private RegistrationType registrationType;

    @Column(name = "registration_number", nullable = false, unique = true, length = 100)
    private String registrationNumber;

    @Column(name = "registration_date", nullable = false)
    private LocalDate registrationDate;

    @Column(name = "issuing_authority", nullable = false, length = 255)
    private String issuingAuthority;

    /**
     * Date the registration is valid until. Null indicates a
     * perpetual/non-expiring registration.
     */
    @Column(name = "valid_till")
    private LocalDate validTill;

    /**
     * Storage path/URL of the scanned registration certificate.
     */
    @Column(name = "certificate_path", length = 500)
    private String certificatePath;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ngo_id", nullable = false, unique = true)
    private Ngo ngo;
}
