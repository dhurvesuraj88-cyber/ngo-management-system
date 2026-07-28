package com.ngo.donormanagment.service;

import java.util.List;

import com.ngo.donormanagment.dto.DonorHistoryRequest;
import com.ngo.donormanagment.dto.DonorHistoryResponse;

public interface DonorHistoryService {

    DonorHistoryResponse create(DonorHistoryRequest request);

    List<DonorHistoryResponse> getAll();

    DonorHistoryResponse getById(Long id);

    DonorHistoryResponse update(Long id, DonorHistoryRequest request);

    void delete(Long id);
}