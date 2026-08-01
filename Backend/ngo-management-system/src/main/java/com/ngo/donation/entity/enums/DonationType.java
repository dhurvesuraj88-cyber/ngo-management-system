package com.ngo.donation.entity.enums;

/**
 * Whether a donation was collected online (via a payment gateway) or
 * offline (in person / bank transfer). Determines whether a donation
 * carries an {@code DonationOnlinePayment} or {@code DonationOfflineCollection}
 * child record.
 */
public enum DonationType {
    ONLINE,
    OFFLINE
}
