package com.ngo.accounting.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ngo.accounting.entity.VoucherItem;

@Repository
public interface VoucherItemRepository extends JpaRepository<VoucherItem, Long> {
    List<VoucherItem> findByVoucherVoucherId(Long voucherId);
    List<VoucherItem> findByChartOfAccountAccountId(Long accountId);

    @Query("SELECT vi FROM VoucherItem vi WHERE vi.chartOfAccount.accountId = :accountId AND vi.voucher.voucherDate BETWEEN :startDate AND :endDate ORDER BY vi.voucher.voucherDate ASC, vi.itemId ASC")
    List<VoucherItem> findLedgerItemsForAccount(
        @Param("accountId") Long accountId, 
        @Param("startDate") LocalDate startDate, 
        @Param("endDate") LocalDate endDate
    );
}
