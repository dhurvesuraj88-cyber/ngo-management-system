package com.ngo.inventory.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.inventory.entity.ClothesInventory;

@Repository
public interface ClothesInventoryRepository extends JpaRepository<ClothesInventory, Long> {

    Optional<ClothesInventory> findByInventory_InventoryId(Long inventoryId);

}