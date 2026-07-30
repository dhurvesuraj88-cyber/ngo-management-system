package com.ngo.inventory.serviceIMPL;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.exception.DuplicateResourceException;
import com.ngo.exception.ResourceNotFoundException;
import com.ngo.inventory.entity.EquipmentInventory;
import com.ngo.inventory.entity.InventoryMaster;
import com.ngo.inventory.repository.EquipmentInventoryRepository;
import com.ngo.inventory.repository.InventoryMasterRepository;
import com.ngo.inventory.service.EquipmentInventoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class EquipmentInventoryServiceImpl implements EquipmentInventoryService {

    private final EquipmentInventoryRepository equipmentRepository;
    private final InventoryMasterRepository inventoryRepository;

    @Override
    public EquipmentInventory saveEquipment(EquipmentInventory equipment) {

        InventoryMaster inventory = inventoryRepository.findById(
                equipment.getInventory().getInventoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory not found"));

        if (equipment.getSerialNumber() != null &&
                equipmentRepository.existsBySerialNumber(equipment.getSerialNumber())) {

            throw new DuplicateResourceException(
                    "Equipment already exists with serial number : "
                            + equipment.getSerialNumber());
        }

        equipment.setInventory(inventory);

        return equipmentRepository.save(equipment);
    }

    @Override
    public List<EquipmentInventory> getAllEquipment() {
        return equipmentRepository.findAll();
    }

    @Override
    public EquipmentInventory getEquipmentById(Long equipmentId) {

        return equipmentRepository.findById(equipmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Equipment not found with id : " + equipmentId));
    }

    @Override
    public EquipmentInventory getEquipmentByInventoryId(Long inventoryId) {

        return equipmentRepository.findByInventoryInventoryId(inventoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Equipment not found for Inventory ID : " + inventoryId));
    }

    @Override
    public EquipmentInventory updateEquipment(Long equipmentId,
                                              EquipmentInventory equipment) {

        EquipmentInventory existing = getEquipmentById(equipmentId);

        InventoryMaster inventory = inventoryRepository.findById(
                equipment.getInventory().getInventoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory not found"));

        if (equipment.getSerialNumber() != null &&
                !equipment.getSerialNumber().equals(existing.getSerialNumber()) &&
                equipmentRepository.existsBySerialNumber(equipment.getSerialNumber())) {

            throw new DuplicateResourceException(
                    "Equipment already exists with serial number : "
                            + equipment.getSerialNumber());
        }

        existing.setInventory(inventory);
        existing.setEquipmentName(equipment.getEquipmentName());
        existing.setBrand(equipment.getBrand());
        existing.setModelNumber(equipment.getModelNumber());
        existing.setSerialNumber(equipment.getSerialNumber());
        existing.setPurchaseDate(equipment.getPurchaseDate());
        existing.setWarrantyExpiry(equipment.getWarrantyExpiry());
        existing.setAssignedTo(equipment.getAssignedTo());
        existing.setMaintenanceDue(equipment.getMaintenanceDue());
        existing.setEquipmentCondition(equipment.getEquipmentCondition());
        existing.setEquipmentStatus(equipment.getEquipmentStatus());
        existing.setLastServiceDate(equipment.getLastServiceDate());
        existing.setNextServiceDate(equipment.getNextServiceDate());
        existing.setRemarks(equipment.getRemarks());

        return equipmentRepository.save(existing);
    }

    @Override
    public void deleteEquipment(Long equipmentId) {

        EquipmentInventory equipment = getEquipmentById(equipmentId);

        equipmentRepository.delete(equipment);
    }

}