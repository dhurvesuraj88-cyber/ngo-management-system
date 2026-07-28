package com.ngo.donormanagment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ngo.donormanagment.entity.DonationFrequency;



public interface DonationFrequencyRepository
        extends JpaRepository<DonationFrequency, Long> {

}