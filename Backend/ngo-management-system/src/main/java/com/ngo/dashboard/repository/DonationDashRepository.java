package com.ngo.dashboard.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.dashboard.entity.DonationMaster;
import com.ngo.dashboard.enums.DonationStatus;

@Repository
public interface DonationDashRepository extends JpaRepository<DonationMaster, Long> {

    List<DonationMaster> findByDonorId(Long donorId);

    List<DonationMaster> findByProjectProjectId(Long projectId);

    List<DonationMaster> findByStatus(DonationStatus status);

}