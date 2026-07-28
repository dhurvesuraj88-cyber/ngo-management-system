package com.ngo.donormanagment.serviceImpl;

 

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.donormanagment.dto.DonorSegmentationRequest;
import com.ngo.donormanagment.dto.DonorSegmentationResponse;
import com.ngo.donormanagment.entity.DonorSegmentation;
import com.ngo.donormanagment.entity.IndividualDonor;
import com.ngo.donormanagment.repository.DonorSegmentationRepository;
import com.ngo.donormanagment.repository.IndividualDonorRepository;
import com.ngo.donormanagment.service.DonorSegmentationService;




@Service
public class DonorSegmentationServiceImpl
        implements DonorSegmentationService {

    private final DonorSegmentationRepository repository;
    private final IndividualDonorRepository donorRepository;

    public DonorSegmentationServiceImpl(
            DonorSegmentationRepository repository,
            IndividualDonorRepository donorRepository) {

        this.repository = repository;
        this.donorRepository = donorRepository;
    }

    @Override
    public DonorSegmentationResponse create(
            DonorSegmentationRequest request) {

        IndividualDonor donor = donorRepository.findById(
                request.getDonorId())
                .orElseThrow(() ->
                        new RuntimeException("Donor Not Found"));

        DonorSegmentation segment = new DonorSegmentation();

        segment.setDonor(donor);
        segment.setSegmentName(request.getSegmentName());
        segment.setCriteria(request.getCriteria());

        return map(repository.save(segment));
    }

    @Override
    public List<DonorSegmentationResponse> getAll() {

        return repository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public DonorSegmentationResponse getById(Long id) {

        DonorSegmentation segment = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Segment Not Found"));

        return map(segment);
    }

    @Override
    public DonorSegmentationResponse update(
            Long id,
            DonorSegmentationRequest request) {

        DonorSegmentation segment = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Segment Not Found"));

        IndividualDonor donor = donorRepository.findById(
                request.getDonorId())
                .orElseThrow(() ->
                        new RuntimeException("Donor Not Found"));

        segment.setDonor(donor);
        segment.setSegmentName(request.getSegmentName());
        segment.setCriteria(request.getCriteria());

        return map(repository.save(segment));
    }

    @Override
    public void delete(Long id) {

        repository.deleteById(id);
    }

    private DonorSegmentationResponse map(
            DonorSegmentation segment) {

        DonorSegmentationResponse response =
                new DonorSegmentationResponse();

        response.setSegmentId(segment.getSegmentId());
        response.setDonorId(segment.getDonor().getDonorId());
        response.setSegmentName(segment.getSegmentName());
        response.setCriteria(segment.getCriteria());
        response.setCreatedAt(segment.getCreatedAt());

        return response;
    }
}