package com.ngo.donormanagment.repository;

 

import org.springframework.data.jpa.repository.JpaRepository;

import com.ngo.donormanagment.entity.DonorSegmentation;



public interface DonorSegmentationRepository
        extends JpaRepository<DonorSegmentation, Long> {

}