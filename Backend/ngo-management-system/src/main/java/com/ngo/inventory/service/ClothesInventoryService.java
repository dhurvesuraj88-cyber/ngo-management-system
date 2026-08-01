package com.ngo.inventory.service;

import java.util.List;

import com.ngo.inventory.entity.ClothesInventory;

public interface ClothesInventoryService {

    ClothesInventory saveClothes(ClothesInventory clothesInventory);

    List<ClothesInventory> getAllClothes();

    ClothesInventory getClothesById(Long clothesId);

    ClothesInventory getClothesByInventoryId(Long inventoryId);

    ClothesInventory updateClothes(Long clothesId, ClothesInventory clothesInventory);

    void deleteClothes(Long clothesId);

}