package com.ngo.inventory.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ngo.inventory.entity.EquipmentInventory;
import com.ngo.inventory.enums.EquipmentCondition;
import com.ngo.inventory.enums.EquipmentName;
import com.ngo.inventory.enums.EquipmentStatus;

public interface EquipmentInventoryRepository extends JpaRepository<EquipmentInventory, Long> {

    Optional<EquipmentInventory> findByInventoryInventoryId(Long inventoryId);

    Optional<EquipmentInventory> findBySerialNumber(String serialNumber);

    boolean existsBySerialNumber(String serialNumber);

    List<EquipmentInventory> findByEquipmentStatus(EquipmentStatus equipmentStatus);

    List<EquipmentInventory> findByEquipmentCondition(EquipmentCondition equipmentCondition);

    List<EquipmentInventory> findByEquipmentName(EquipmentName equipmentName);
}