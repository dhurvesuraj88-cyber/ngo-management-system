package com.ngo.donation.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.donation.entity.Donation80GReceipt;

@Repository
public interface Donation80GReceiptRepository extends JpaRepository<Donation80GReceipt, Long> {

    Optional<Donation80GReceipt> findByDonationId(Long donationId);

    boolean existsByReceiptNumber(String receiptNumber);

    long countByReceiptNumberStartingWith(String prefix);
}
