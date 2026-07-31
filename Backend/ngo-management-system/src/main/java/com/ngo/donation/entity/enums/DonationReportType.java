package com.ngo.donation.entity.enums;

/**
 * Which grouping/aggregation a donation report applies. Not a
 * persisted column — used only as a request parameter for
 * {@code DonationReportController}.
 */
public enum DonationReportType {
    DAILY,
    MONTHLY,
    YEARLY,
    MODE_WISE,
    CATEGORY_WISE,
    CAMPAIGN_WISE,
    DONOR_WISE
}
