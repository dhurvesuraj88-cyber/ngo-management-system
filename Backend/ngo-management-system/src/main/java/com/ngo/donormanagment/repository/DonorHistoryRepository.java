package com.ngo.donormanagment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.donormanagment.entity.DonorHistory;

@Repository
public interface DonorHistoryRepository extends JpaRepository<DonorHistory, Long> {

}