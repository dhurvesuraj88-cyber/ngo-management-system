package com.ngo.inventory.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.inventory.entity.InventoryMaster;
import com.ngo.inventory.enums.InventoryCategory;
import com.ngo.inventory.enums.InventoryStatus;
import com.ngo.inventory.service.InventoryMasterService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class InventoryMasterController {


    private final InventoryMasterService inventoryService;



    // Create Inventory
    @PostMapping
    public ResponseEntity<InventoryMaster> createInventory(
            @RequestBody InventoryMaster inventory) {

        return new ResponseEntity<>(
                inventoryService.createInventory(inventory),
                HttpStatus.CREATED
        );
    }



    // Get All Inventory
    @GetMapping
    public ResponseEntity<List<InventoryMaster>> getAllInventory() {

        return ResponseEntity.ok(
                inventoryService.getAllInventory()
        );
    }




    // Get Inventory By ID
    @GetMapping("/{id}")
    public ResponseEntity<InventoryMaster> getInventoryById(
            @PathVariable Long id) {


        return ResponseEntity.ok(
                inventoryService.getInventoryById(id)
        );
    }





    // Update Inventory
    @PutMapping("/{id}")
    public ResponseEntity<InventoryMaster> updateInventory(
            @PathVariable Long id,
            @RequestBody InventoryMaster inventory) {


        return ResponseEntity.ok(
                inventoryService.updateInventory(id, inventory)
        );
    }





    // Soft Delete Inventory
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteInventory(
            @PathVariable Long id) {


        inventoryService.deleteInventory(id);

        return ResponseEntity.ok(
                "Inventory deleted successfully"
        );
    }





    // Find By Inventory Code
    @GetMapping("/code/{inventoryCode}")
    public ResponseEntity<InventoryMaster> getByInventoryCode(
            @PathVariable String inventoryCode) {


        return ResponseEntity.ok(
                inventoryService.getByInventoryCode(inventoryCode)
        );
    }






    // Get Inventory By Category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<InventoryMaster>> getByCategory(
            @PathVariable InventoryCategory category) {


        return ResponseEntity.ok(
                inventoryService.getInventoryByCategory(category)
        );
    }






    // Get Inventory By Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<InventoryMaster>> getByStatus(
            @PathVariable InventoryStatus status) {


        return ResponseEntity.ok(
                inventoryService.getInventoryByStatus(status)
        );
    }






    // Search Inventory
    @GetMapping("/search")
    public ResponseEntity<List<InventoryMaster>> searchInventory(
            @RequestParam String keyword) {


        return ResponseEntity.ok(
                inventoryService.searchInventory(keyword)
        );
    }






    // Low Stock Alert
    @GetMapping("/low-stock")
    public ResponseEntity<List<InventoryMaster>> lowStockInventory() {


        return ResponseEntity.ok(
                inventoryService.getLowStockInventory()
        );
    }






    // Out Of Stock
    @GetMapping("/out-of-stock")
    public ResponseEntity<List<InventoryMaster>> outOfStockItems() {


        return ResponseEntity.ok(
                inventoryService.getOutOfStockItems()
        );
    }






    // Donation Inventory
    @GetMapping("/donation")
    public ResponseEntity<List<InventoryMaster>> donationInventory() {


        return ResponseEntity.ok(
                inventoryService.getDonationInventory()
        );
    }






    // Expiry Required Inventory
    @GetMapping("/expiry-required")
    public ResponseEntity<List<InventoryMaster>> expiryRequiredInventory() {


        return ResponseEntity.ok(
                inventoryService.getExpiryRequiredInventory()
        );
    }






    // Dashboard Summary
    @GetMapping("/dashboard-summary")
    public ResponseEntity<List<Object[]>> dashboardSummary() {


        return ResponseEntity.ok(
                inventoryService.getInventorySummary()
        );
    }






    // Total Available Quantity
    @GetMapping("/total-quantity")
    public ResponseEntity<Integer> totalQuantity() {


        return ResponseEntity.ok(
                inventoryService.getTotalAvailableQuantity()
        );
    }

}