package com.ngo.profile.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.profile.entity.Ngo;

@Repository
public interface NgoRepository extends JpaRepository<Ngo, Long> {

    Optional<Ngo> findByNgoCode(String ngoCode);

    Optional<Ngo> findByEmail(String email);

    boolean existsByNgoCode(String ngoCode);

    boolean existsByEmail(String email);

    List<Ngo> findByDeletedFalse();
}