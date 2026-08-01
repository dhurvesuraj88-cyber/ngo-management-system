package com.ngo.donation.entity.enums;

/**
 * Specific instrument/channel through which a donation was made.
 * {@code RAZORPAY} and {@code STRIPE} are online modes; the remainder
 * are offline modes.
 */
public enum DonationMode {
    RAZORPAY,
    STRIPE,
    CASH,
    CHEQUE,
    UPI,
    CARD_SWIPE,
    BANK_TRANSFER,
    NEFT,
    RTGS,
    IMPS
}
