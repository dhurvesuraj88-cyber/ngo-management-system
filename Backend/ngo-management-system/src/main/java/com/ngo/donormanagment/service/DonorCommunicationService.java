package com.ngo.donormanagment.service;

import java.util.List;

import com.ngo.donormanagment.dto.DonorCommunicationRequest;
import com.ngo.donormanagment.dto.DonorCommunicationResponse;


public interface DonorCommunicationService {

    DonorCommunicationResponse create(DonorCommunicationRequest request);

    List<DonorCommunicationResponse> getAll();

    DonorCommunicationResponse getById(Long id);

    DonorCommunicationResponse update(Long id, DonorCommunicationRequest request);

    void delete(Long id);
}