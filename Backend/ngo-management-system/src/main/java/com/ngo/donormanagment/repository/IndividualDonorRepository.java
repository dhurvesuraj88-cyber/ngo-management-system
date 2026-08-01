package com.ngo.donormanagment.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.donormanagment.entity.IndividualDonor;

 ;


@Repository
public interface IndividualDonorRepository 
        extends JpaRepository<IndividualDonor, Long> {


}