package com.ngo.donation.entity.enums;

/**
 * Cause/category a donation is directed toward. {@code CUSTOM} is paired
 * with {@code Donation.customCategoryName} for causes not covered by the
 * predefined list.
 */
public enum DonationCategory {
    GENERAL,
    EDUCATION,
    HEALTH,
    WOMEN_EMPOWERMENT,
    CHILD_WELFARE,
    FOOD,
    MEDICAL,
    ENVIRONMENT,
    ANIMAL_WELFARE,
    EMERGENCY_RELIEF,
    TEMPLE,
    MOSQUE,
    CHURCH,
    GURUDWARA,
    CUSTOM
}
