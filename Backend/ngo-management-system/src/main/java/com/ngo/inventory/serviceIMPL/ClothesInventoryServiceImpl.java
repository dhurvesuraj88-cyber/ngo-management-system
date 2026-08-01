package com.ngo.inventory.serviceIMPL;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.exception.DuplicateResourceException;
import com.ngo.exception.ResourceNotFoundException;
import com.ngo.inventory.entity.ClothesInventory;
import com.ngo.inventory.repository.ClothesInventoryRepository;
import com.ngo.inventory.repository.InventoryMasterRepository;
import com.ngo.inventory.service.ClothesInventoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ClothesInventoryServiceImpl implements ClothesInventoryService {

    private final ClothesInventoryRepository clothesRepository;
    private final InventoryMasterRepository inventoryRepository;

    @Override
    public ClothesInventory saveClothes(ClothesInventory clothesInventory) {

        inventoryRepository.findById(clothesInventory.getInventory().getInventoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Inventory not found with id : "
                                + clothesInventory.getInventory().getInventoryId()));

        if (clothesRepository.findByInventory_InventoryId(
                clothesInventory.getInventory().getInventoryId()).isPresent()) {

            throw new DuplicateResourceException(
                    "Clothes inventory already exists for this inventory.");
        }

        return clothesRepository.save(clothesInventory);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClothesInventory> getAllClothes() {
        return clothesRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public ClothesInventory getClothesById(Long clothesId) {

        return clothesRepository.findById(clothesId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Clothes not found with id : " + clothesId));
    }

    @Override
    @Transactional(readOnly = true)
    public ClothesInventory getClothesByInventoryId(Long inventoryId) {

        return clothesRepository.findByInventory_InventoryId(inventoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Clothes not found for inventory id : " + inventoryId));
    }

    @Override
    public ClothesInventory updateClothes(Long clothesId,
            ClothesInventory clothesInventory) {

        ClothesInventory existing = getClothesById(clothesId);

        inventoryRepository.findById(clothesInventory.getInventory().getInventoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Inventory not found with id : "
                                + clothesInventory.getInventory().getInventoryId()));

        existing.setInventory(clothesInventory.getInventory());
        existing.setClothType(clothesInventory.getClothType());
        existing.setGender(clothesInventory.getGender());
        existing.setSize(clothesInventory.getSize());
        existing.setColor(clothesInventory.getColor());
        existing.setMaterial(clothesInventory.getMaterial());
     
        existing.setBrand(clothesInventory.getBrand());
        existing.setRemarks(clothesInventory.getRemarks());

        return clothesRepository.save(existing);
    }

    @Override
    public void deleteClothes(Long clothesId) {

        ClothesInventory existing = getClothesById(clothesId);

        clothesRepository.delete(existing);
    }

}