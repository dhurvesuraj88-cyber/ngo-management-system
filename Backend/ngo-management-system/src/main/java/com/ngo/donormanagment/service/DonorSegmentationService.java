package com.ngo.donormanagment.service;

import java.util.List;

import com.ngo.donormanagment.dto.DonorSegmentationRequest;
import com.ngo.donormanagment.dto.DonorSegmentationResponse;

public interface DonorSegmentationService {

    DonorSegmentationResponse create(DonorSegmentationRequest request);

    List<DonorSegmentationResponse> getAll();

    DonorSegmentationResponse getById(Long id);

    DonorSegmentationResponse update(Long id, DonorSegmentationRequest request);

    void delete(Long id);
}