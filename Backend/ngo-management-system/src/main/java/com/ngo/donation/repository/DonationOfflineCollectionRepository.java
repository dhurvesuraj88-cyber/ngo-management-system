package com.ngo.donation.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.donation.entity.DonationOfflineCollection;

@Repository
public interface DonationOfflineCollectionRepository
        extends JpaRepository<DonationOfflineCollection, Long> {

    Optional<DonationOfflineCollection> findByDonationId(Long donationId);
}
