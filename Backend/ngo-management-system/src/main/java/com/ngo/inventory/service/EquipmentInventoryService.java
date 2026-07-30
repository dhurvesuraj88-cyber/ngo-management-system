package com.ngo.inventory.service;

import java.util.List;

import com.ngo.inventory.entity.EquipmentInventory;

public interface EquipmentInventoryService {

    EquipmentInventory saveEquipment(EquipmentInventory equipment);

    List<EquipmentInventory> getAllEquipment();

    EquipmentInventory getEquipmentById(Long equipmentId);

    EquipmentInventory getEquipmentByInventoryId(Long inventoryId);

    EquipmentInventory updateEquipment(Long equipmentId, EquipmentInventory equipment);

    void deleteEquipment(Long equipmentId);

}