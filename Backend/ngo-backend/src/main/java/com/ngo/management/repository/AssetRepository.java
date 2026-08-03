package com.ngo.management.repository;

import com.ngo.management.model.AssetRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssetRepository extends JpaRepository<AssetRecord, Long> {
    List<AssetRecord> findByCategory(String category);
}
