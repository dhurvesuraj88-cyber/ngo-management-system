package com.ngo.donormanagment.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.donormanagment.dto.DonorHistoryRequest;
import com.ngo.donormanagment.dto.DonorHistoryResponse;
import com.ngo.donormanagment.entity.DonorHistory;
import com.ngo.donormanagment.entity.IndividualDonor;
import com.ngo.donormanagment.repository.DonorHistoryRepository;
import com.ngo.donormanagment.repository.IndividualDonorRepository;
import com.ngo.donormanagment.service.DonorHistoryService;

@Service
public class DonorHistoryServiceImpl implements DonorHistoryService {

    private final DonorHistoryRepository historyRepository;
    private final IndividualDonorRepository donorRepository;

    public DonorHistoryServiceImpl(
            DonorHistoryRepository historyRepository,
            IndividualDonorRepository donorRepository) {

        this.historyRepository = historyRepository;
        this.donorRepository = donorRepository;
    }

    @Override
    public DonorHistoryResponse create(DonorHistoryRequest request) {

        IndividualDonor donor = donorRepository.findById(request.getDonorId())
                .orElseThrow(() -> new RuntimeException("Donor not found"));

        DonorHistory history = new DonorHistory();

        history.setDonor(donor);
        history.setDonationDate(request.getDonationDate());
        history.setAmount(request.getAmount());
        history.setCampaign(request.getCampaign());
        history.setPaymentMode(request.getPaymentMode());
        history.setReceiptNo(request.getReceiptNo());
        history.setRemarks(request.getRemarks());

        DonorHistory savedHistory = historyRepository.save(history);

        return mapToResponse(savedHistory);
    }

    @Override
    public List<DonorHistoryResponse> getAll() {

        return historyRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public DonorHistoryResponse getById(Long id) {

        DonorHistory history = historyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Donor History not found"));

        return mapToResponse(history);
    }

    @Override
    public DonorHistoryResponse update(Long id, DonorHistoryRequest request) {

        DonorHistory history = historyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Donor History not found"));

        IndividualDonor donor = donorRepository.findById(request.getDonorId())
                .orElseThrow(() -> new RuntimeException("Donor not found"));

        history.setDonor(donor);
        history.setDonationDate(request.getDonationDate());
        history.setAmount(request.getAmount());
        history.setCampaign(request.getCampaign());
        history.setPaymentMode(request.getPaymentMode());
        history.setReceiptNo(request.getReceiptNo());
        history.setRemarks(request.getRemarks());

        DonorHistory updatedHistory = historyRepository.save(history);

        return mapToResponse(updatedHistory);
    }

    @Override
    public void delete(Long id) {

        DonorHistory history = historyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Donor History not found"));

        historyRepository.delete(history);
    }

    private DonorHistoryResponse mapToResponse(DonorHistory history) {

        DonorHistoryResponse response = new DonorHistoryResponse();

        response.setHistoryId(history.getHistoryId());
        response.setDonorId(history.getDonor().getDonorId());
        response.setDonationDate(history.getDonationDate());
        response.setAmount(history.getAmount());
        response.setCampaign(history.getCampaign());
        response.setPaymentMode(history.getPaymentMode());
        response.setReceiptNo(history.getReceiptNo());
        response.setRemarks(history.getRemarks());
        response.setCreatedAt(history.getCreatedAt());

        return response;
    }
}