package com.ngo.inventory.serviceIMPL;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.exception.DuplicateResourceException;
import com.ngo.exception.ResourceNotFoundException;
import com.ngo.inventory.entity.InventoryMaster;
import com.ngo.inventory.entity.MedicineInventory;
import com.ngo.inventory.repository.InventoryMasterRepository;
import com.ngo.inventory.repository.MedicineInventoryRepository;
import com.ngo.inventory.service.MedicineInventoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class MedicineInventoryServiceImpl implements MedicineInventoryService {

    private final MedicineInventoryRepository medicineRepository;
    private final InventoryMasterRepository inventoryRepository;

    @Override
    public MedicineInventory saveMedicine(MedicineInventory medicine) {

        InventoryMaster inventory = inventoryRepository
                .findById(medicine.getInventory().getInventoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Inventory not found"));

        if (medicineRepository.existsByBatchNumber(medicine.getBatchNumber())) {
            throw new DuplicateResourceException(
                    "Medicine already exists with batch number : " + medicine.getBatchNumber());
        }

        medicine.setInventory(inventory);

        return medicineRepository.save(medicine);
    }

    @Override
    public List<MedicineInventory> getAllMedicines() {
        return medicineRepository.findAll();
    }

    @Override
    public MedicineInventory getMedicineById(Long medicineId) {

        return medicineRepository.findById(medicineId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Medicine not found with id : " + medicineId));
    }

    @Override
    public MedicineInventory getMedicineByInventoryId(Long inventoryId) {

        return medicineRepository.findByInventoryInventoryId(inventoryId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Medicine not found for Inventory ID : " + inventoryId));
    }

    @Override
    public MedicineInventory updateMedicine(Long medicineId,
                                            MedicineInventory medicine) {

        MedicineInventory existing = getMedicineById(medicineId);

        InventoryMaster inventory = inventoryRepository
                .findById(medicine.getInventory().getInventoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Inventory not found"));

        if (!existing.getBatchNumber().equals(medicine.getBatchNumber())
                && medicineRepository.existsByBatchNumber(medicine.getBatchNumber())) {

            throw new DuplicateResourceException(
                    "Medicine already exists with batch number : "
                            + medicine.getBatchNumber());
        }

        existing.setInventory(inventory);
        existing.setMedicineName(medicine.getMedicineName());
        existing.setBatchNumber(medicine.getBatchNumber());
        existing.setManufacturer(medicine.getManufacturer());
        existing.setManufacturingDate(medicine.getManufacturingDate());
        existing.setExpiryDate(medicine.getExpiryDate());
        existing.setDosage(medicine.getDosage());
        existing.setStorageTemperature(medicine.getStorageTemperature());

        return medicineRepository.save(existing);
    }

    @Override
    public void deleteMedicine(Long medicineId) {

        MedicineInventory medicine = getMedicineById(medicineId);

        medicineRepository.delete(medicine);
    }
}