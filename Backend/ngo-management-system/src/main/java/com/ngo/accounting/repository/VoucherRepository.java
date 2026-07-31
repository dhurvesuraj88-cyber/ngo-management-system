package com.ngo.accounting.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ngo.accounting.entity.Voucher;
import com.ngo.accounting.enums.VoucherStatus;
import com.ngo.accounting.enums.VoucherType;

@Repository
public interface VoucherRepository extends JpaRepository<Voucher, Long> {
    List<Voucher> findByVoucherType(VoucherType voucherType);
    List<Voucher> findByStatus(VoucherStatus status);
    List<Voucher> findByVoucherDateBetweenOrderByVoucherDateDesc(LocalDate startDate, LocalDate endDate);
    
    @Query("SELECT v FROM Voucher v WHERE v.voucherDate BETWEEN :startDate AND :endDate ORDER BY v.voucherDate ASC, v.voucherId ASC")
    List<Voucher> findVouchersInDateRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
}
