package com.ngo.vendormanagement.service;

import java.util.List;

import com.ngo.vendormanagement.dto.request.VendorRegistrationRequest;
import com.ngo.vendormanagement.dto.response.VendorRegistrationResponse;

public interface VendorRegistrationService {

    VendorRegistrationResponse createVendor(VendorRegistrationRequest request);

    VendorRegistrationResponse updateVendor(Long vendorId, VendorRegistrationRequest request);

    VendorRegistrationResponse getVendorById(Long vendorId);

    List<VendorRegistrationResponse> getAllVendors();

    void deleteVendor(Long vendorId);

}