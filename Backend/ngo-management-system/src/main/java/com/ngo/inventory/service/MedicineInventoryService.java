package com.ngo.inventory.service;

import java.util.List;

import com.ngo.inventory.entity.MedicineInventory;

public interface MedicineInventoryService {

    MedicineInventory saveMedicine(MedicineInventory medicine);

    List<MedicineInventory> getAllMedicines();

    MedicineInventory getMedicineById(Long medicineId);

    MedicineInventory getMedicineByInventoryId(Long inventoryId);

    MedicineInventory updateMedicine(Long medicineId, MedicineInventory medicine);

    void deleteMedicine(Long medicineId);

}