package com.ngo.donormanagment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.donormanagment.entity.DonorCommunication;


@Repository
public interface DonorCommunicationRepository
extends JpaRepository<DonorCommunication,Long>{


}