package com.ngo.fundraising.repository;

import com.ngo.fundraising.entity.QrPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface QrPaymentRepository extends JpaRepository<QrPayment, Long> {

    Optional<QrPayment> findByCampaignIdAndDeletedFalse(Long campaignId);

    boolean existsByCampaignIdAndDeletedFalse(Long campaignId);
}
