package com.ngo.donormanagment.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.donormanagment.dto.DonorCommunicationRequest;
import com.ngo.donormanagment.dto.DonorCommunicationResponse;
import com.ngo.donormanagment.entity.DonorCommunication;
import com.ngo.donormanagment.entity.IndividualDonor;
import com.ngo.donormanagment.repository.DonorCommunicationRepository;
import com.ngo.donormanagment.repository.IndividualDonorRepository;
import com.ngo.donormanagment.service.DonorCommunicationService;

@Service
public class DonorCommunicationServiceImpl implements DonorCommunicationService {

    private final DonorCommunicationRepository repository;
    private final IndividualDonorRepository donorRepository;

    public DonorCommunicationServiceImpl(
            DonorCommunicationRepository repository,
            IndividualDonorRepository donorRepository) {

        this.repository = repository;
        this.donorRepository = donorRepository;
    }

    @Override
    public DonorCommunicationResponse create(DonorCommunicationRequest request) {

        IndividualDonor donor = donorRepository.findById(request.getDonorId())
                .orElseThrow(() -> new RuntimeException("Donor Not Found"));

        DonorCommunication communication = new DonorCommunication();

        communication.setDonor(donor);
        communication.setCommunicationType(request.getCommunicationType());
        communication.setSubject(request.getSubject());
        communication.setMessage(request.getMessage());
        communication.setStatus(request.getStatus());

        DonorCommunication saved = repository.save(communication);

        return mapToResponse(saved);
    }

    @Override
    public List<DonorCommunicationResponse> getAll() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public DonorCommunicationResponse getById(Long id) {

        DonorCommunication communication = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record Not Found"));

        return mapToResponse(communication);
    }

    @Override
    public DonorCommunicationResponse update(Long id,
            DonorCommunicationRequest request) {

        DonorCommunication communication = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record Not Found"));

        IndividualDonor donor = donorRepository.findById(request.getDonorId())
                .orElseThrow(() -> new RuntimeException("Donor Not Found"));

        communication.setDonor(donor);
        communication.setCommunicationType(request.getCommunicationType());
        communication.setSubject(request.getSubject());
        communication.setMessage(request.getMessage());
        communication.setStatus(request.getStatus());

        DonorCommunication updated = repository.save(communication);

        return mapToResponse(updated);
    }

    @Override
    public void delete(Long id) {

        DonorCommunication communication = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record Not Found"));

        repository.delete(communication);
    }

    private DonorCommunicationResponse mapToResponse(DonorCommunication communication) {

        DonorCommunicationResponse response = new DonorCommunicationResponse();

        response.setCommunicationId(communication.getCommunicationId());
        response.setDonorId(communication.getDonor().getDonorId());
        response.setCommunicationType(communication.getCommunicationType());
        response.setSubject(communication.getSubject());
        response.setMessage(communication.getMessage());
        response.setCommunicationDate(communication.getCommunicationDate());
        response.setStatus(communication.getStatus());

        return response;
    }
}