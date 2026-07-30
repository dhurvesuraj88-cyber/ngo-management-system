package com.ngo.inventory.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ngo.inventory.entity.FoodInventory;
import com.ngo.inventory.enums.FoodType;

public interface FoodInventoryRepository extends JpaRepository<FoodInventory, Long> {

    Optional<FoodInventory> findByInventoryInventoryId(Long inventoryId);

    Optional<FoodInventory> findByBatchNumber(String batchNumber);

    boolean existsByBatchNumber(String batchNumber);

    List<FoodInventory> findByFoodType(FoodType foodType);

}