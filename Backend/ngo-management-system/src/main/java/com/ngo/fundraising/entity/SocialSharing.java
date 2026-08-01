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

import java.time.LocalDateTime;

/**
 * Social media sharing configuration and share-count tracking for a
 * single {@link Campaign}. Owning side of a one-to-one relationship
 * back to {@code Campaign} via the unique {@code campaign_id} foreign
 * key on {@code social_sharing} — a campaign has at most one social
 * sharing record.
 */
@Getter
@Setter
@ToString(exclude = "campaign")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "social_sharing")
public class SocialSharing extends BaseEntity {

    @Column(name = "facebook_url", length = 500)
    private String facebookUrl;

    @Column(name = "instagram_url", length = 500)
    private String instagramUrl;

    @Column(name = "linkedin_url", length = 500)
    private String linkedinUrl;

    @Column(name = "twitter_url", length = 500)
    private String twitterUrl;

    @Column(name = "whatsapp_share_url", length = 500)
    private String whatsappShareUrl;

    @Column(name = "share_count", nullable = false)
    @Builder.Default
    private long shareCount = 0L;

    @Column(name = "last_shared_date")
    private LocalDateTime lastSharedDate;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "campaign_id", nullable = false, unique = true)
    private Campaign campaign;
}
