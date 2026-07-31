package com.ngo.donation.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ngo.profile.entity.BaseEntity;
import com.ngo.profile.entity.NgoBranch;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
 * In-person/manual collection details for an offline {@link Donation}
 * (Cash, Cheque, UPI, Card Swipe, Bank Transfer, NEFT, RTGS, IMPS).
 * Holds a one-to-one, owning relationship back to {@link Donation} via
 * the {@code donation_id} foreign key on {@code donation_offline_collection}.
 */
@Getter
@Setter
@ToString(exclude = {"donation", "branch"})
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "donation_offline_collection")
public class DonationOfflineCollection extends BaseEntity {

    @Column(name = "collection_date", nullable = false)
    private LocalDate collectionDate;

    @Column(name = "collector_name", nullable = false, length = 255)
    private String collectorName;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    /**
     * The NGO branch that collected this donation, reusing the existing
     * {@link NgoBranch} entity from the Profile module rather than
     * duplicating branch data here.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id")
    private NgoBranch branch;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "donation_id", nullable = false, unique = true)
    private Donation donation;
}
