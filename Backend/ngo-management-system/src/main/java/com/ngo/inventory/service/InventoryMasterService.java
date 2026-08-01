package com.ngo.inventory.service;

import java.util.List;

import com.ngo.inventory.entity.InventoryMaster;
import com.ngo.inventory.enums.InventoryCategory;
import com.ngo.inventory.enums.InventoryStatus;

public interface InventoryMasterService {


    // Create Inventory
    InventoryMaster createInventory(InventoryMaster inventory);


    // Update Inventory
    InventoryMaster updateInventory(Long inventoryId, InventoryMaster inventory);


    // Get all inventory
    List<InventoryMaster> getAllInventory();


    // Get inventory by ID
    InventoryMaster getInventoryById(Long inventoryId);


    // Get inventory by code
    InventoryMaster getByInventoryCode(String inventoryCode);


    // Delete inventory
    void deleteInventory(Long inventoryId);


    // Get inventory by category
    List<InventoryMaster> getInventoryByCategory(
            InventoryCategory category
    );


    // Get inventory by status
    List<InventoryMaster> getInventoryByStatus(
            InventoryStatus status
    );


    // Search inventory
    List<InventoryMaster> searchInventory(
            String keyword
    );


    // Low stock alert
    List<InventoryMaster> getLowStockInventory();


    // Out of stock items
    List<InventoryMaster> getOutOfStockItems();


    // Donation inventory
    List<InventoryMaster> getDonationInventory();


    // Expiry required inventory
    List<InventoryMaster> getExpiryRequiredInventory();


    // Dashboard summary
    List<Object[]> getInventorySummary();


    // Total quantity
    Integer getTotalAvailableQuantity();

}