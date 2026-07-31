package com.ngo.donation.mail;

/**
 * Wraps low-level mail sending failures (SMTP connection issues,
 * malformed addresses) as an unchecked exception, consistent with the
 * rest of this project's service layer not declaring checked exceptions.
 */
public class DonationMailException extends RuntimeException {

    public DonationMailException(String message, Throwable cause) {
        super(message, cause);
    }
}
