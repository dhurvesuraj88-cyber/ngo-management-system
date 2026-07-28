package com.ngo.donormanagment.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.donormanagment.dto.DonationFrequencyRequest;
import com.ngo.donormanagment.dto.DonationFrequencyResponse;
import com.ngo.donormanagment.entity.DonationFrequency;
import com.ngo.donormanagment.entity.IndividualDonor;
import com.ngo.donormanagment.repository.DonationFrequencyRepository;
import com.ngo.donormanagment.repository.IndividualDonorRepository;
import com.ngo.donormanagment.service.DonationFrequencyService;


@Service
public class DonationServiceFrequencyImpl implements DonationFrequencyService {

    private final DonationFrequencyRepository repository;
    private final IndividualDonorRepository donorRepository;

    public DonationServiceFrequencyImpl(
            DonationFrequencyRepository repository,
            IndividualDonorRepository donorRepository) {

        this.repository = repository;
        this.donorRepository = donorRepository;
    }

    @Override
    public DonationFrequencyResponse create(DonationFrequencyRequest request) {

        IndividualDonor donor = donorRepository.findById(request.getDonorId())
                .orElseThrow(() -> new RuntimeException("Donor Not Found"));

        DonationFrequency frequency = new DonationFrequency();

        frequency.setDonor(donor);
        frequency.setFrequencyType(request.getFrequencyType());
        frequency.setNextDonationDate(request.getNextDonationDate());
        frequency.setReminderStatus(request.getReminderStatus());

        return mapToResponse(repository.save(frequency));
    }

    @Override
    public List<DonationFrequencyResponse> getAll() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public DonationFrequencyResponse getById(Long id) {

        DonationFrequency frequency = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record Not Found"));

        return mapToResponse(frequency);
    }

    @Override
    public DonationFrequencyResponse update(Long id,
            DonationFrequencyRequest request) {

        DonationFrequency frequency = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record Not Found"));

        IndividualDonor donor = donorRepository.findById(request.getDonorId())
                .orElseThrow(() -> new RuntimeException("Donor Not Found"));

        frequency.setDonor(donor);
        frequency.setFrequencyType(request.getFrequencyType());
        frequency.setNextDonationDate(request.getNextDonationDate());
        frequency.setReminderStatus(request.getReminderStatus());

        return mapToResponse(repository.save(frequency));
    }

    @Override
    public void delete(Long id) {

        repository.deleteById(id);
    }

    private DonationFrequencyResponse mapToResponse(
            DonationFrequency frequency) {

        DonationFrequencyResponse response =
                new DonationFrequencyResponse();

        response.setFrequencyId(frequency.getFrequencyId());
        response.setDonorId(frequency.getDonor().getDonorId());
        response.setFrequencyType(frequency.getFrequencyType());
        response.setNextDonationDate(frequency.getNextDonationDate());
        response.setReminderStatus(frequency.getReminderStatus());
        response.setCreatedAt(frequency.getCreatedAt());

        return response;
    }

}