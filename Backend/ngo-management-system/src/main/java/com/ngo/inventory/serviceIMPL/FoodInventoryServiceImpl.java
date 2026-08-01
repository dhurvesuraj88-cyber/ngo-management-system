package com.ngo.inventory.serviceIMPL;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.exception.DuplicateResourceException;
import com.ngo.exception.ResourceNotFoundException;
import com.ngo.inventory.entity.FoodInventory;
import com.ngo.inventory.entity.InventoryMaster;
import com.ngo.inventory.repository.FoodInventoryRepository;
import com.ngo.inventory.repository.InventoryMasterRepository;
import com.ngo.inventory.service.FoodInventoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class FoodInventoryServiceImpl implements FoodInventoryService {

    private final FoodInventoryRepository foodRepository;
    private final InventoryMasterRepository inventoryRepository;

    @Override
    public FoodInventory saveFood(FoodInventory foodInventory) {

        InventoryMaster inventory = inventoryRepository
                .findById(foodInventory.getInventory().getInventoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Inventory not found"));

        if (foodInventory.getBatchNumber() != null
                && foodRepository.existsByBatchNumber(foodInventory.getBatchNumber())) {
            throw new DuplicateResourceException(
                    "Food batch already exists: " + foodInventory.getBatchNumber());
        }

        foodInventory.setInventory(inventory);

        return foodRepository.save(foodInventory);
    }

    @Override
    public List<FoodInventory> getAllFood() {
        return foodRepository.findAll();
    }

    @Override
    public FoodInventory getFoodById(Long foodId) {
        return foodRepository.findById(foodId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Food not found with id : " + foodId));
    }

    @Override
    public FoodInventory getFoodByInventoryId(Long inventoryId) {

        return foodRepository.findByInventoryInventoryId(inventoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Food not found for Inventory ID : " + inventoryId));
    }

    @Override
    public FoodInventory updateFood(Long foodId, FoodInventory foodInventory) {

        FoodInventory existing = getFoodById(foodId);

        InventoryMaster inventory = inventoryRepository
                .findById(foodInventory.getInventory().getInventoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Inventory not found"));

        if (foodInventory.getBatchNumber() != null
                && !foodInventory.getBatchNumber().equals(existing.getBatchNumber())
                && foodRepository.existsByBatchNumber(foodInventory.getBatchNumber())) {

            throw new DuplicateResourceException(
                    "Food batch already exists: " + foodInventory.getBatchNumber());
        }

        existing.setInventory(inventory);
        existing.setFoodType(foodInventory.getFoodType());
        existing.setBatchNumber(foodInventory.getBatchNumber());
        existing.setManufactureDate(foodInventory.getManufactureDate());
        existing.setExpiryDate(foodInventory.getExpiryDate());
        existing.setStorageTemperature(foodInventory.getStorageTemperature());
        existing.setStorageLocation(foodInventory.getStorageLocation());
        existing.setRemarks(foodInventory.getRemarks());

        return foodRepository.save(existing);
    }

    @Override
    public void deleteFood(Long foodId) {

        FoodInventory food = getFoodById(foodId);

        foodRepository.delete(food);
    }
}