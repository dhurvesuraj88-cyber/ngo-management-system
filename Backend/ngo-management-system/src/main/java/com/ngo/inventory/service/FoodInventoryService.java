package com.ngo.inventory.service;

import java.util.List;

import com.ngo.inventory.entity.FoodInventory;

public interface FoodInventoryService {

    FoodInventory saveFood(FoodInventory foodInventory);

    List<FoodInventory> getAllFood();

    FoodInventory getFoodById(Long foodId);

    FoodInventory getFoodByInventoryId(Long inventoryId);

    FoodInventory updateFood(Long foodId, FoodInventory foodInventory);

    void deleteFood(Long foodId);

}