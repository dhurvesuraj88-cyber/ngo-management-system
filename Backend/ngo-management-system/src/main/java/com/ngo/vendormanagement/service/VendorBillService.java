package com.ngo.vendormanagement.service;

 

import java.time.LocalDate;
import java.util.List;

import com.ngo.vendormanagement.dto.request.VendorBillRequest;
import com.ngo.vendormanagement.dto.response.VendorBillResponse;

public interface VendorBillService {

    // Create Vendor Bill
    VendorBillResponse createVendorBill(VendorBillRequest request);

    // Update Vendor Bill
    VendorBillResponse updateVendorBill(Long billId, VendorBillRequest request);

    // Get Vendor Bill By Id
    VendorBillResponse getVendorBillById(Long billId);

    // Get All Vendor Bills
    List<VendorBillResponse> getAllVendorBills();

    // Get Bills By Vendor
    List<VendorBillResponse> getBillsByVendorId(Long vendorId);

    // Get Bills By Status
    List<VendorBillResponse> getBillsByStatus(String status);

    // Search By Bill Number
    VendorBillResponse getBillByBillNumber(String billNumber);

    // Search By Invoice Number
    List<VendorBillResponse> searchByInvoiceNumber(String invoiceNumber);

    // Search Bills Between Dates
    List<VendorBillResponse> getBillsBetweenDates(LocalDate startDate,
                                                  LocalDate endDate);

    // Get Overdue Bills
    List<VendorBillResponse> getOverdueBills();

    // Delete Vendor Bill
    void deleteVendorBill(Long billId);
}