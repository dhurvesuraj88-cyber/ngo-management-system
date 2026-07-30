package com.ngo.inventory.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ngo.inventory.entity.MedicineInventory;

public interface MedicineInventoryRepository extends JpaRepository<MedicineInventory, Long> {

    Optional<MedicineInventory> findByInventoryInventoryId(Long inventoryId);

    Optional<MedicineInventory> findByBatchNumber(String batchNumber);

    List<MedicineInventory> findByMedicineNameContainingIgnoreCase(String medicineName);

    boolean existsByBatchNumber(String batchNumber);

}