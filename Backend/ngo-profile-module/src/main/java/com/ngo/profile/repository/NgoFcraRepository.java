package com.ngo.profile.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.profile.entity.NgoFcra;

@Repository
public interface NgoFcraRepository extends JpaRepository<NgoFcra, Long> {

    Optional<NgoFcra> findByNgoId(Long ngoId);

    boolean existsByFcraNumber(String fcraNumber);
}