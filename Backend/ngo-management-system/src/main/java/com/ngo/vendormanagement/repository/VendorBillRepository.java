package com.ngo.vendormanagement.repository;


import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.vendormanagement.entity.BillStatus;
import com.ngo.vendormanagement.entity.VendorBill;

@Repository
public interface VendorBillRepository extends JpaRepository<VendorBill, Long> {

    // Find by Bill Number
    Optional<VendorBill> findByBillNumber(String billNumber);

    // Find by Vendor ID
    List<VendorBill> findByVendorId(Long vendorId);

    // Find by Bill Status
    List<VendorBill> findByStatus(BillStatus status);

    // Find by Invoice Number
    List<VendorBill> findByInvoiceNumberContainingIgnoreCase(String invoiceNumber);

    // Find bills between dates
    List<VendorBill> findByBillDateBetween(LocalDate startDate, LocalDate endDate);

    // Find bills due before a date
    List<VendorBill> findByDueDateBefore(LocalDate dueDate);

    // Find bills due after a date
    List<VendorBill> findByDueDateAfter(LocalDate dueDate);

    // Find bills by payment method
    List<VendorBill> findByPaymentMethodIgnoreCase(String paymentMethod);

    // Search by description
    List<VendorBill> findByDescriptionContainingIgnoreCase(String description);

    // Check duplicate bill number
    boolean existsByBillNumber(String billNumber);

    // Delete by Bill Number
    void deleteByBillNumber(String billNumber);
}