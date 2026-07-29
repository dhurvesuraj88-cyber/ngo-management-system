package com.ngo.fundraising.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ngo.fundraising.entity.enums.CampaignStatus;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Aggregate root of the Fundraising Campaign module. Represents a single
 * fundraising campaign and owns — by composition — every record scoped
 * to it: donations, its QR payment configuration, and its social sharing
 * configuration.
 *
 * <p>{@code currentAmount} is a running total maintained incrementally by
 * {@code DonationServiceImpl} as successful donations are recorded,
 * updated, or removed, rather than recomputed by summing donations on
 * every read — the same pattern used by other running-balance fields in
 * this codebase. Cascading and orphan removal are enabled on every
 * association here so that removing a campaign consistently removes
 * everything scoped to it, mirroring the composition pattern used by the
 * Event Management module's {@code Event} aggregate root.</p>
 */
@Getter
@Setter
@ToString(exclude = {"donations", "qrPayment", "socialSharing"})
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "campaign",
        indexes = {
                @Index(name = "idx_campaign_status", columnList = "campaign_status"),
                @Index(name = "idx_campaign_start_date", columnList = "start_date")
        })
@JsonIgnoreProperties({"donations", "qrPayment", "socialSharing"})
public class Campaign extends BaseEntity {

    @Column(name = "campaign_code", nullable = false, unique = true, length = 50)
    private String campaignCode;

    @Column(name = "campaign_name", nullable = false, length = 255)
    private String campaignName;

    @Column(name = "campaign_description", columnDefinition = "TEXT")
    private String campaignDescription;

    @Column(name = "campaign_category", length = 100)
    private String campaignCategory;

    @Column(name = "campaign_type", length = 100)
    private String campaignType;

    @Column(name = "organizer_name", nullable = false, length = 150)
    private String organizerName;

    @Column(name = "organizer_email", nullable = false, length = 150)
    private String organizerEmail;

    @Column(name = "organizer_phone", length = 15)
    private String organizerPhone;

    @Column(name = "target_amount", nullable = false, precision = 14, scale = 2)
    private BigDecimal targetAmount;

    @Column(name = "current_amount", nullable = false, precision = 14, scale = 2)
    @Builder.Default
    private BigDecimal currentAmount = BigDecimal.ZERO;

    @Column(name = "currency", nullable = false, length = 3)
    @Builder.Default
    private String currency = "INR";

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "campaign_status", nullable = false, length = 20)
    @Builder.Default
    private CampaignStatus campaignStatus = CampaignStatus.DRAFT;

    @Column(name = "banner_image_url", length = 500)
    private String bannerImageUrl;

    @Column(name = "qr_code_image_url", length = 500)
    private String qrCodeImageUrl;

    @Column(name = "social_share_url", length = 500)
    private String socialShareUrl;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    // ------------------------------------------------------------------
    // Associations (child owns the campaign_id foreign key)
    // ------------------------------------------------------------------

    @OneToMany(mappedBy = "campaign", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<Donation> donations = new ArrayList<>();

    @OneToOne(mappedBy = "campaign", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private QrPayment qrPayment;

    @OneToOne(mappedBy = "campaign", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private SocialSharing socialSharing;
}
