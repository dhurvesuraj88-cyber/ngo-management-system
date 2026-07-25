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
 * PAN and GST details of an NGO. Holds a one-to-one, owning
 * relationship back to {@link Ngo} via the {@code ngo_id} foreign
 * key on {@code ngo_tax_details}.
 *
 * <p>GST fields are nullable since GST registration is optional for
 * many NGOs depending on the nature and scale of their taxable
 * activities; {@code gstAvailable} is the authoritative flag
 * indicating whether the GST fields are populated.</p>
 */
@Getter
@Setter
@ToString(exclude = "ngo")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "ngo_tax_details")
public class NgoTaxDetails extends BaseEntity {

    @Column(name = "pan_number", nullable = false, unique = true, length = 10)
    private String panNumber;

    @Column(name = "pan_holder_name", nullable = false, length = 255)
    private String panHolderName;

    /**
     * Storage path/URL of the scanned PAN card.
     */
    @Column(name = "pan_file", length = 500)
    private String panFile;

    @Column(name = "gst_available", nullable = false)
    @Builder.Default
    private boolean gstAvailable = false;

    @Column(name = "gst_number", unique = true, length = 15)
    private String gstNumber;

    @Column(name = "gst_registration_date")
    private LocalDate gstRegistrationDate;

    /**
     * Storage path/URL of the scanned GST registration certificate.
     */
    @Column(name = "gst_certificate", length = 500)
    private String gstCertificate;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ngo_id", nullable = false, unique = true)
    private Ngo ngo;
}
