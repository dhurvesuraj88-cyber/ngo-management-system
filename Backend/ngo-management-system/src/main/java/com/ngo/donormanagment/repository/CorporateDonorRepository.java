package com.ngo.donormanagment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.donormanagment.entity.CorporateDonor;



@Repository
public interface CorporateDonorRepository
extends JpaRepository<CorporateDonor,Long>{


}