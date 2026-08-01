package com.ngo.dashboard.service;

import java.util.List;

import com.ngo.dashboard.entity.DonationMaster;

public interface DonationService {

    DonationMaster createDonation(DonationMaster donation);

    List<DonationMaster> getAllDonations();

    DonationMaster getDonationById(Long id);

    DonationMaster updateDonation(Long id, DonationMaster donation);

    void deleteDonation(Long id);

    List<DonationMaster> getDonationsByDonor(Long donorId);

}