package com.ngo.donation.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.donation.entity.DonationOnlinePayment;

@Repository
public interface DonationOnlinePaymentRepository
        extends JpaRepository<DonationOnlinePayment, Long> {

    Optional<DonationOnlinePayment> findByDonationId(Long donationId);

    Optional<DonationOnlinePayment> findByTransactionId(String transactionId);

    Optional<DonationOnlinePayment> findByGatewayOrderId(String gatewayOrderId);
}
