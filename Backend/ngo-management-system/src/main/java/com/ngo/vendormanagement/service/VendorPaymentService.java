package com.ngo.vendormanagement.service;




import java.util.List;

import com.ngo.vendormanagement.dto.request.VendorPaymentRequest;
import com.ngo.vendormanagement.dto.response.VendorPaymentResponse;

public interface VendorPaymentService {

    VendorPaymentResponse createPayment(VendorPaymentRequest request);

    VendorPaymentResponse updatePayment(Long paymentId, VendorPaymentRequest request);

    VendorPaymentResponse getPaymentById(Long paymentId);

    List<VendorPaymentResponse> getAllPayments();

    List<VendorPaymentResponse> getPaymentsByVendor(Long vendorId);

    List<VendorPaymentResponse> getPaymentsByBill(Long billId);

    void deletePayment(Long paymentId);
}