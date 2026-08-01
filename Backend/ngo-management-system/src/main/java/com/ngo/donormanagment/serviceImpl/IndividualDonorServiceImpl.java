package com.ngo.donormanagment.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.donormanagment.dto.IndividualDonorRequest;
import com.ngo.donormanagment.dto.IndividualDonorResponse;
import com.ngo.donormanagment.entity.IndividualDonor;
import com.ngo.donormanagment.repository.IndividualDonorRepository;
import com.ngo.donormanagment.service.IndividualDonorService;

@Service
public class IndividualDonorServiceImpl implements IndividualDonorService {

    private final IndividualDonorRepository repository;

    public IndividualDonorServiceImpl(IndividualDonorRepository repository) {
        this.repository = repository;
    }

    @Override
    public IndividualDonorResponse create(IndividualDonorRequest request) {

        IndividualDonor donor = new IndividualDonor();

        donor.setFirstName(request.getFirstName());
        donor.setLastName(request.getLastName());
        donor.setEmail(request.getEmail());
        donor.setMobile(request.getMobile());
        donor.setDateOfBirth(request.getDateOfBirth());
        donor.setAddress(request.getAddress());
        donor.setOccupation(request.getOccupation());
        donor.setPreferredCommunication(request.getPreferredCommunication());
        donor.setStatus("ACTIVE");

        IndividualDonor saved = repository.save(donor);

        return mapToResponse(saved);
    }

    @Override
    public List<IndividualDonorResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public IndividualDonorResponse getById(Long id) {

        IndividualDonor donor = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Donor Not Found"));

        return mapToResponse(donor);
    }

    @Override
    public IndividualDonorResponse update(Long id, IndividualDonorRequest request) {

        IndividualDonor donor = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Donor Not Found"));

        donor.setFirstName(request.getFirstName());
        donor.setLastName(request.getLastName());
        donor.setEmail(request.getEmail());
        donor.setMobile(request.getMobile());
        donor.setDateOfBirth(request.getDateOfBirth());
        donor.setAddress(request.getAddress());
        donor.setOccupation(request.getOccupation());
        donor.setPreferredCommunication(request.getPreferredCommunication());

        IndividualDonor updated = repository.save(donor);

        return mapToResponse(updated);
    }

    @Override
    public void delete(Long id) {

        IndividualDonor donor = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Donor Not Found"));

        repository.delete(donor);
    }

    private IndividualDonorResponse mapToResponse(IndividualDonor donor) {

        IndividualDonorResponse response = new IndividualDonorResponse();

        response.setDonorId(donor.getDonorId());
        response.setFirstName(donor.getFirstName());
        response.setLastName(donor.getLastName());
        response.setEmail(donor.getEmail());
        response.setMobile(donor.getMobile());
        response.setDateOfBirth(donor.getDateOfBirth());
        response.setAddress(donor.getAddress());
        response.setOccupation(donor.getOccupation());
        response.setPreferredCommunication(donor.getPreferredCommunication());
        response.setStatus(donor.getStatus());
        response.setCreatedAt(donor.getCreatedAt());
        response.setUpdatedAt(donor.getUpdatedAt());

        return response;
    }
}