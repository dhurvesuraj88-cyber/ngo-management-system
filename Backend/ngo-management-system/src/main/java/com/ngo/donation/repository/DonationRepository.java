package com.ngo.donation.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ngo.donation.entity.Donation;
import com.ngo.donation.entity.enums.DonationMode;
import com.ngo.donation.entity.enums.DonationStatus;
import com.ngo.donation.entity.enums.DonationType;

@Repository
public interface DonationRepository
        extends JpaRepository<Donation, Long>, JpaSpecificationExecutor<Donation> {
	
    Optional<Donation> findByDonationNumber(String donationNumber);

    boolean existsByDonationNumber(String donationNumber);

    List<Donation> findByNgoIdAndDeletedFalse(Long ngoId);

    Optional<Donation> findByNgoIdAndIdAndDeletedFalse(Long ngoId, Long donationId);

    List<Donation> findByRecurringScheduleIdAndDeletedFalse(Long recurringScheduleId);

    long countByNgoIdAndDeletedFalse(Long ngoId);

    long countByDonationNumberStartingWith(String prefix);

    // ==========================
    // Dashboard Statistics
    // ==========================

    long countByNgoIdAndStatusAndDeletedFalse(Long ngoId, DonationStatus status);

    long countByNgoIdAndModeAndDeletedFalse(Long ngoId, DonationMode mode);

    long countByNgoIdAndDonationTypeAndDeletedFalse(Long ngoId, DonationType donationType);

    long countByNgoIdAndRecurringScheduleIsNotNullAndDeletedFalse(Long ngoId);

    @Query("SELECT COALESCE(SUM(d.amount), 0) FROM Donation d " +
            "WHERE d.ngo.id = :ngoId AND d.deleted = false AND d.status = :status")
    BigDecimal sumAmountByNgoAndStatus(@Param("ngoId") Long ngoId, @Param("status") DonationStatus status);

    @Query("SELECT COALESCE(SUM(d.amount), 0) FROM Donation d " +
            "WHERE d.ngo.id = :ngoId AND d.deleted = false AND d.status = :status " +
            "AND d.donationDate BETWEEN :fromDate AND :toDate")
    BigDecimal sumAmountByNgoStatusAndDateRange(@Param("ngoId") Long ngoId, @Param("status") DonationStatus status,
                                                @Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);

    @Query("SELECT COUNT(d) FROM Donation d " +
            "WHERE d.ngo.id = :ngoId AND d.deleted = false AND d.status = :status " +
            "AND d.donationDate BETWEEN :fromDate AND :toDate")
    long countByNgoStatusAndDateRange(@Param("ngoId") Long ngoId, @Param("status") DonationStatus status,
                                      @Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);

    /**
     * Top donors by total donated amount. Deliberately excludes
     * {@code anonymous = true} donations — surfacing an anonymous
     * donor's identity on a leaderboard would defeat the point of the
     * anonymous donation feature. Grouped by donor name only, since
     * this system doesn't (yet) have a deduplicated Donor entity —
     * two different donors who happen to share a name will be merged
     * in this ranking.
     */
    @Query("SELECT d.donorName, SUM(d.amount), COUNT(d) FROM Donation d " +
            "WHERE d.ngo.id = :ngoId AND d.deleted = false AND d.status = :status AND d.anonymous = false " +
            "GROUP BY d.donorName ORDER BY SUM(d.amount) DESC")
    List<Object[]> findTopDonors(@Param("ngoId") Long ngoId, @Param("status") DonationStatus status, Pageable pageable);

    /**
     * Monthly donation trend (total amount + count per calendar month)
     * from {@code fromDate} onward. Uses a native query for
     * {@code DATE_FORMAT}, which isn't portable outside MySQL — matches
     * the rest of this project, which already targets MySQL only.
     */
    @Query(value = "SELECT DATE_FORMAT(d.donation_date, '%Y-%m') AS period, " +
            "COALESCE(SUM(d.amount), 0) AS total, COUNT(*) AS cnt " +
            "FROM donation d " +
            "WHERE d.ngo_id = :ngoId AND d.deleted = false AND d.status = :status " +
            "AND d.donation_date >= :fromDate " +
            "GROUP BY period ORDER BY period ASC", nativeQuery = true)
    List<Object[]> findMonthlyTrends(@Param("ngoId") Long ngoId, @Param("status") String status,
                                     @Param("fromDate") LocalDate fromDate);

    // ==========================
    // Reports
    // ==========================

    @Query("SELECT d.donationDate, SUM(d.amount), COUNT(d) FROM Donation d " +
            "WHERE d.ngo.id = :ngoId AND d.deleted = false AND d.status = :status " +
            "AND d.donationDate BETWEEN :fromDate AND :toDate " +
            "GROUP BY d.donationDate ORDER BY d.donationDate ASC")
    List<Object[]> findDailyReport(@Param("ngoId") Long ngoId, @Param("status") DonationStatus status,
                                   @Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT DATE_FORMAT(d.donation_date, '%Y-%m') AS period, " +
            "COALESCE(SUM(d.amount), 0), COUNT(*) " +
            "FROM donation d WHERE d.ngo_id = :ngoId AND d.deleted = false AND d.status = :status " +
            "AND d.donation_date BETWEEN :fromDate AND :toDate " +
            "GROUP BY period ORDER BY period ASC", nativeQuery = true)
    List<Object[]> findMonthlyReport(@Param("ngoId") Long ngoId, @Param("status") String status,
                                     @Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT YEAR(d.donation_date) AS yr, COALESCE(SUM(d.amount), 0), COUNT(*) " +
            "FROM donation d WHERE d.ngo_id = :ngoId AND d.deleted = false AND d.status = :status " +
            "AND d.donation_date BETWEEN :fromDate AND :toDate " +
            "GROUP BY yr ORDER BY yr ASC", nativeQuery = true)
    List<Object[]> findYearlyReport(@Param("ngoId") Long ngoId, @Param("status") String status,
                                    @Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);

    @Query("SELECT d.mode, SUM(d.amount), COUNT(d) FROM Donation d " +
            "WHERE d.ngo.id = :ngoId AND d.deleted = false AND d.status = :status " +
            "AND d.donationDate BETWEEN :fromDate AND :toDate " +
            "GROUP BY d.mode ORDER BY SUM(d.amount) DESC")
    List<Object[]> findModeWiseReport(@Param("ngoId") Long ngoId, @Param("status") DonationStatus status,
                                      @Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);

    @Query("SELECT d.category, SUM(d.amount), COUNT(d) FROM Donation d " +
            "WHERE d.ngo.id = :ngoId AND d.deleted = false AND d.status = :status " +
            "AND d.donationDate BETWEEN :fromDate AND :toDate " +
            "GROUP BY d.category ORDER BY SUM(d.amount) DESC")
    List<Object[]> findCategoryWiseReport(@Param("ngoId") Long ngoId, @Param("status") DonationStatus status,
                                          @Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);

    @Query("SELECT COALESCE(d.campaign.campaignName, 'Uncategorized'), SUM(d.amount), COUNT(d) FROM Donation d " +
            "WHERE d.ngo.id = :ngoId AND d.deleted = false AND d.status = :status " +
            "AND d.donationDate BETWEEN :fromDate AND :toDate " +
            "GROUP BY d.campaign.campaignName ORDER BY SUM(d.amount) DESC")
    List<Object[]> findCampaignWiseReport(@Param("ngoId") Long ngoId, @Param("status") DonationStatus status,
                                         @Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);

    /**
     * Donor-wise breakdown. Anonymous donations are grouped together
     * under a single "Anonymous Donor" row rather than by name — the
     * money is still fully accounted for (unlike the Top Donors
     * leaderboard, a financial report can't simply omit rows), but an
     * anonymous donor's identity still isn't exposed here.
     */
    @Query("SELECT CASE WHEN d.anonymous = true THEN 'Anonymous Donor' ELSE d.donorName END, " +
            "SUM(d.amount), COUNT(d) FROM Donation d " +
            "WHERE d.ngo.id = :ngoId AND d.deleted = false AND d.status = :status " +
            "AND d.donationDate BETWEEN :fromDate AND :toDate " +
            "GROUP BY CASE WHEN d.anonymous = true THEN 'Anonymous Donor' ELSE d.donorName END " +
            "ORDER BY SUM(d.amount) DESC")
    List<Object[]> findDonorWiseReport(@Param("ngoId") Long ngoId, @Param("status") DonationStatus status,
                                       @Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);



	// ==========================================================
	// Campaign Statistics
	// ==========================================================

	long countByCampaignIdAndDeletedFalse(Long campaignId);

	long countByCampaignIdAndStatusAndDeletedFalse(
	        Long campaignId,
	        DonationStatus status);

	@Query("""
	SELECT COALESCE(MAX(d.amount), 0)
	FROM Donation d
	WHERE d.campaign.id = :campaignId
	AND d.status = :status
	AND d.deleted = false
	""")
	BigDecimal maxSuccessfulAmountByCampaignId(
	        @Param("campaignId") Long campaignId,
	        @Param("status") DonationStatus status);
}
