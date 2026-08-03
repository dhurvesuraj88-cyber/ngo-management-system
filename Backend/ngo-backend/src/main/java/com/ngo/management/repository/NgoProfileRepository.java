package com.ngo.management.repository;

import com.ngo.management.model.NgoProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NgoProfileRepository extends JpaRepository<NgoProfile, Long> {
}
