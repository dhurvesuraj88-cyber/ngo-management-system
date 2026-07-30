package com.ngo.vendormanagement.service;

import java.util.List;

import com.ngo.vendormanagement.dto.request.VendorPerformanceRequest;
import com.ngo.vendormanagement.dto.response.VendorPerformanceResponse;

public interface VendorPerformanceService {

    VendorPerformanceResponse createPerformance(VendorPerformanceRequest request);

    VendorPerformanceResponse updatePerformance(Long performanceId,
                                                VendorPerformanceRequest request);

    VendorPerformanceResponse getPerformanceById(Long performanceId);

    List<VendorPerformanceResponse> getAllPerformance();

    List<VendorPerformanceResponse> getPerformanceByVendor(Long vendorId);

    void deletePerformance(Long performanceId);
}
