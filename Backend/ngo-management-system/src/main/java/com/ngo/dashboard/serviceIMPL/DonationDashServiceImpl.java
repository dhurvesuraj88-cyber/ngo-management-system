package com.ngo.dashboard.serviceIMPL;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.dashboard.entity.DonationMaster;
import com.ngo.dashboard.repository.DonationDashRepository;
import com.ngo.dashboard.service.DonationService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class DonationDashServiceImpl implements DonationService {


    private final DonationDashRepository donationRepository;


    @Override
    public DonationMaster createDonation(DonationMaster donation) {

        return donationRepository.save(donation);
    }


    @Override
    public List<DonationMaster> getAllDonations() {

        return donationRepository.findAll();
    }


    @Override
    public DonationMaster getDonationById(Long id) {

        return donationRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Donation not found with id : " + id)
                );
    }

    @Override
    public DonationMaster updateDonation(Long id, DonationMaster donation) {

        DonationMaster existing = getDonationById(id);

        existing.setProject(donation.getProject());
        existing.setDonorId(donation.getDonorId());
        existing.setDonationType(donation.getDonationType());
        existing.setAmount(donation.getAmount());
        existing.setPaymentMode(donation.getPaymentMode());
        existing.setTransactionId(donation.getTransactionId());
        existing.setDonationDate(donation.getDonationDate());
        existing.setReceiptNo(donation.getReceiptNo());
        existing.setStatus(donation.getStatus());

        return donationRepository.save(existing);
    }



    @Override
    public void deleteDonation(Long id) {

        DonationMaster donation = getDonationById(id);

        donationRepository.delete(donation);
    }



    @Override
    public List<DonationMaster> getDonationsByDonor(Long donorId) {

        return donationRepository.findByDonorId(donorId);
    }

}