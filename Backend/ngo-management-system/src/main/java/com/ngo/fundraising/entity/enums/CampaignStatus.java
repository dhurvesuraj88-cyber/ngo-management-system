package com.ngo.fundraising.entity.enums;

/**
 * Lifecycle status of a fundraising campaign, from initial planning
 * through completion, pausing, or cancellation. Drives report
 * classification (active / completed) and governs which operations
 * (e.g. accepting donations) are permitted at a given point in the
 * campaign's lifecycle.
 */
public enum CampaignStatus {
    DRAFT,
    ACTIVE,
    PAUSED,
    COMPLETED,
    CANCELLED,
    EXPIRED
}
