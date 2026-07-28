package com.ngo.donormanagment.service;

import java.util.List;

import com.ngo.donormanagment.dto.DonationFrequencyRequest;
import com.ngo.donormanagment.dto.DonationFrequencyResponse;

public interface DonationFrequencyService {

    DonationFrequencyResponse create(DonationFrequencyRequest request);

    List<DonationFrequencyResponse> getAll();

    DonationFrequencyResponse getById(Long id);

    DonationFrequencyResponse update(Long id, DonationFrequencyRequest request);

    void delete(Long id);
}