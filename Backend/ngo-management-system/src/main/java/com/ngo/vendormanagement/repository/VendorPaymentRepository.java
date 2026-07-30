package com.ngo.vendormanagement.repository;


import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.vendormanagement.entity.PaymentStatus;
import com.ngo.vendormanagement.entity.VendorPayment;

@Repository
public interface VendorPaymentRepository extends JpaRepository<VendorPayment, Long> {

    Optional<VendorPayment> findByPaymentReference(String paymentReference);

    List<VendorPayment> findByVendorId(Long vendorId);

    List<VendorPayment> findByBillId(Long billId);

    List<VendorPayment> findByPaymentStatus(PaymentStatus paymentStatus);

    List<VendorPayment> findByPaymentDateBetween(LocalDate startDate, LocalDate endDate);

    boolean existsByPaymentReference(String paymentReference);
}