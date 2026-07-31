package com.ngo.donation.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.donation.entity.DonationReceipt;

@Repository
public interface DonationReceiptRepository extends JpaRepository<DonationReceipt, Long> {

    Optional<DonationReceipt> findByDonationId(Long donationId);

    boolean existsByReceiptNumber(String receiptNumber);

    long countByReceiptNumberStartingWith(String prefix);
}
