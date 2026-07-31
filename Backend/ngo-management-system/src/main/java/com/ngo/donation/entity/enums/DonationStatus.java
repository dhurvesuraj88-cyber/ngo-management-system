package com.ngo.donation.entity.enums;

/**
 * Payment/collection status of a donation. Offline donations are
 * generally recorded as {@code SUCCESS} at the point of collection;
 * online donations start {@code PENDING} until the gateway confirms
 * the payment.
 */
public enum DonationStatus {
    PENDING,
    SUCCESS,
    FAILED
}
