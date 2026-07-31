package com.ngo.dashboard.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.dashboard.entity.VolunteerMaster;

@Repository
public interface VolunteerMasterRepository extends JpaRepository<VolunteerMaster, Long> {

    Optional<VolunteerMaster> findByVolunteerCode(String volunteerCode);

    boolean existsByVolunteerCode(String volunteerCode);
}