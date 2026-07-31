package com.ngo.donation.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ngo.donation.entity.enums.DonationCategory;
import com.ngo.donation.entity.enums.DonationMode;
import com.ngo.donation.entity.enums.DonorType;
import com.ngo.donation.entity.enums.RecurringFrequency;
import com.ngo.donation.entity.enums.RecurringStatus;
import com.ngo.fundraising.entity.Campaign;
import com.ngo.profile.entity.BaseEntity;
import com.ngo.profile.entity.Ngo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * A standing instruction to generate a new {@link Donation} on a
 * recurring cadence for the same donor, amount, and purpose. Each
 * generated donation links back to the schedule that produced it via
 * {@code Donation.recurringSchedule}, while this record tracks the
 * schedule's own lifecycle ({@code ACTIVE}/{@code PAUSED}/{@code CANCELLED})
 * and when it is next due to fire.
 */


@Getter
@Setter
@ToString(exclude = "ngo")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "donation_recurring_schedule")
public class DonationRecurringSchedule extends BaseEntity {

    @Column(name = "donor_name", nullable = false, length = 255)
    private String donorName;

    @Enumerated(EnumType.STRING)
    @Column(name = "donor_type", nullable = false, length = 20)
    private DonorType donorType;

    @Column(name = "email", length = 150)
    private String email;

    @Column(name = "phone", length = 15)
    private String phone;

    @Column(name = "pan_number", length = 10)
    private String panNumber;

    @Column(name = "amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(name = "currency", nullable = false, length = 10)
    @Builder.Default
    private String currency = "INR";

    @Column(name = "purpose", length = 255)
    private String purpose;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "campaign_id")
    private Campaign campaign;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 30)
    private DonationCategory category;

    @Column(name = "custom_category_name", length = 100)
    private String customCategoryName;

    @Enumerated(EnumType.STRING)
    @Column(name = "mode", nullable = false, length = 20)
    private DonationMode mode;

    @Enumerated(EnumType.STRING)
    @Column(name = "frequency", nullable = false, length = 20)
    private RecurringFrequency frequency;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    /**
     * Null indicates the schedule has no fixed end date and continues
     * until cancelled.
     */
    @Column(name = "end_date")
    private LocalDate endDate;

    /**
     * Date on which the next donation should be auto-generated.
     * Advanced by the service layer, according to {@code frequency},
     * every time a donation is generated from this schedule.
     */
    @Column(name = "next_due_date", nullable = false)
    private LocalDate nextDueDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private RecurringStatus status = RecurringStatus.ACTIVE;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ngo_id", nullable = false)
    private Ngo ngo;
}
