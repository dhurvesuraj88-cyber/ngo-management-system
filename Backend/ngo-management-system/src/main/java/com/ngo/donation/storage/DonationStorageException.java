package com.ngo.donation.storage;

/**
 * Wraps low-level file I/O failures from {@link DonationFileStorageService}
 * as an unchecked exception, consistent with the rest of this project's
 * service layer not declaring checked exceptions.
 */
public class DonationStorageException extends RuntimeException {

    public DonationStorageException(String message, Throwable cause) {
        super(message, cause);
    }
}
