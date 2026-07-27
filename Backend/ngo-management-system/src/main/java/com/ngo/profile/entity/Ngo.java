package com.ngo.profile.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ngo.profile.entity.enums.NgoStatus;
import com.ngo.profile.entity.enums.NgoType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Aggregate root of the NGO Profile module. Represents the core
 * organizational identity of an NGO and owns — by composition — its
 * registration, tax, tax-exemption, and FCRA details, as well as its
 * bank accounts and branches.
 *
 * <p>All child records ({@link NgoRegistration}, {@link NgoTaxDetails},
 * {@link NgoTaxExemption}, {@link NgoFcra}, {@link NgoBankAccount},
 * {@link NgoBranch}) hold the foreign key back to this entity. This keeps
 * the {@code ngo} table itself stable — it never needs a schema change
 * when a new one-to-one profile section is added — and matches the
 * normalized table design (ngo_registration, ngo_tax_details, etc. each
 * carrying an {@code ngo_id} column).</p>
 *
 * <p>{@code registration}, {@code taxDetails}, {@code taxExemption},
 * {@code fcra}, {@code bankAccounts}, and {@code branches} are all part
 * of this aggregate's lifecycle: cascading and orphan removal are
 * enabled so that deleting/detaching a section here is reflected
 * consistently, since these child records have no independent meaning
 * outside their owning NGO.</p>
 */
@Getter
@Setter
@ToString(exclude = {"registration", "taxDetails", "taxExemption", "fcra", "bankAccounts", "branches"})
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "ngo")
@JsonIgnoreProperties({"registration", "taxDetails", "taxExemption", "fcra", "bankAccounts", "branches"})
public class Ngo extends BaseEntity {

    @Column(name = "ngo_name", nullable = false, length = 255)
    private String ngoName;

    @Column(name = "short_name", length = 100)
    private String shortName;

    /**
     * System-wide unique code identifying this NGO, used as a stable
     * external reference distinct from the surrogate primary key.
     */
    @Column(name = "ngo_code", nullable = false, unique = true, length = 50)
    private String ngoCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "ngo_type", nullable = false, length = 30)
    private NgoType ngoType;

    @Column(name = "established_date", nullable = false)
    private LocalDate establishedDate;

    @Column(name = "mission", columnDefinition = "TEXT")
    private String mission;

    @Column(name = "vision", columnDefinition = "TEXT")
    private String vision;

    @Column(name = "about", columnDefinition = "TEXT")
    private String about;

    @Column(name = "website", length = 255)
    private String website;

    @Column(name = "email", nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "mobile", nullable = false, length = 15)
    private String mobile;

    @Column(name = "alternate_mobile", length = 15)
    private String alternateMobile;

    /**
     * Storage path/URL of the NGO's logo asset. File bytes are not
     * persisted in this table; only the reference is stored.
     */
    @Column(name = "logo", length = 500)
    private String logo;

    @Column(name = "address", nullable = false, columnDefinition = "TEXT")
    private String address;

    @Column(name = "state", nullable = false, length = 100)
    private String state;

    @Column(name = "district", length = 100)
    private String district;

    @Column(name = "city", nullable = false, length = 100)
    private String city;

    @Column(name = "pincode", nullable = false, length = 10)
    private String pincode;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private NgoStatus status = NgoStatus.ACTIVE;

    // ------------------------------------------------------------------
    // One-to-one profile sections (child owns the ngo_id foreign key)
    // ------------------------------------------------------------------

    @OneToOne(mappedBy = "ngo", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private NgoRegistration registration;

    @OneToOne(mappedBy = "ngo", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private NgoTaxDetails taxDetails;

    @OneToOne(mappedBy = "ngo", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private NgoTaxExemption taxExemption;

    @OneToOne(mappedBy = "ngo", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private NgoFcra fcra;

    // ------------------------------------------------------------------
    // One-to-many collections (child owns the ngo_id foreign key)
    // ------------------------------------------------------------------

    @OneToMany(mappedBy = "ngo", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<NgoBankAccount> bankAccounts = new ArrayList<>();

    @OneToMany(mappedBy = "ngo", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<NgoBranch> branches = new ArrayList<>();
}
