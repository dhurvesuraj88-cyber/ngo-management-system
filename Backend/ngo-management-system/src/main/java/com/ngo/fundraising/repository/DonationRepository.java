package com.ngo.fundraising.repository;

import com.ngo.fundraising.entity.Donation;
import com.ngo.fundraising.entity.enums.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface DonationRepository extends JpaRepository<Donation, Long> {

    Optional<Donation> findByIdAndDeletedFalse(Long id);

    Optional<Donation> findByCampaignIdAndIdAndDeletedFalse(Long campaignId, Long donationId);

    List<Donation> findByCampaignIdAndDeletedFalse(Long campaignId);

    Page<Donation> findByCampaignIdAndDeletedFalse(Long campaignId, Pageable pageable);

    Page<Donation> findByCampaignIdAndPaymentStatusAndDeletedFalse(
            Long campaignId, PaymentStatus paymentStatus, Pageable pageable);

    boolean existsByTransactionIdAndDeletedFalse(String transactionId);

    long countByCampaignIdAndDeletedFalse(Long campaignId);

    long countByCampaignIdAndDeletedFalseAndPaymentStatus(Long campaignId, PaymentStatus paymentStatus);

    long countByDeletedFalse();

    long countByDeletedFalseAndPaymentStatus(PaymentStatus paymentStatus);

    @Query("select coalesce(sum(d.amount), 0) from Donation d "
            + "where d.campaign.id = :campaignId and d.deleted = false and d.paymentStatus = 'SUCCESS'")
    BigDecimal sumSuccessfulAmountByCampaignId(@Param("campaignId") Long campaignId);

    @Query("select coalesce(sum(d.amount), 0) from Donation d where d.deleted = false and d.paymentStatus = 'SUCCESS'")
    BigDecimal sumSuccessfulAmount();

    @Query("select coalesce(max(d.amount), 0) from Donation d "
            + "where d.campaign.id = :campaignId and d.deleted = false and d.paymentStatus = 'SUCCESS'")
    BigDecimal maxSuccessfulAmountByCampaignId(@Param("campaignId") Long campaignId);

    @Query("select d.paymentMethod as method, coalesce(sum(d.amount), 0) as total from Donation d "
            + "where d.deleted = false and d.paymentStatus = 'SUCCESS' group by d.paymentMethod")
    List<Object[]> sumAmountGroupedByPaymentMethod();

    @Query("select d.paymentStatus as status, count(d) as total from Donation d "
            + "where d.deleted = false group by d.paymentStatus")
    List<Object[]> countGroupedByPaymentStatus();

    @Query("select function('YEAR', d.donationDate) as yr, function('MONTH', d.donationDate) as mth, "
            + "coalesce(sum(d.amount), 0) as total, count(d) as cnt "
            + "from Donation d where d.deleted = false and d.paymentStatus = 'SUCCESS' and d.donationDate is not null "
            + "group by function('YEAR', d.donationDate), function('MONTH', d.donationDate) "
            + "order by function('YEAR', d.donationDate) desc, function('MONTH', d.donationDate) desc")
    List<Object[]> sumAmountGroupedByMonth();
}
