package com.ngo.donation.entity.enums;

/**
 * File format for exporting a donation report. Not a persisted column —
 * used only as a request parameter for {@code DonationReportController}.
 */
public enum ExportFormat {
    EXCEL,
    CSV,
    PDF
}
