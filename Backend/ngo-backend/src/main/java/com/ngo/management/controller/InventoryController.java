package com.ngo.management.controller;

import com.ngo.management.model.InventoryItem;
import com.ngo.management.repository.InventoryItemRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin(origins = "*")
public class InventoryController {

    private final InventoryItemRepository inventoryRepo;

    public InventoryController(InventoryItemRepository inventoryRepo) {
        this.inventoryRepo = inventoryRepo;
    }

    @GetMapping
    public List<InventoryItem> getAllItems(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String status) {
        return inventoryRepo.findAll().stream()
                .filter(i -> search == null || search.trim().isEmpty() ||
                        (i.getItemName() != null && i.getItemName().toLowerCase().contains(search.toLowerCase())) ||
                        (i.getWarehouse() != null && i.getWarehouse().toLowerCase().contains(search.toLowerCase())))
                .filter(i -> category == null || category.trim().isEmpty() || "All".equalsIgnoreCase(category) || (i.getCategory() != null && i.getCategory().equalsIgnoreCase(category)))
                .filter(i -> status == null || status.trim().isEmpty() || "All".equalsIgnoreCase(status) || (i.getStatus() != null && i.getStatus().equalsIgnoreCase(status)))
                .collect(Collectors.toList());
    }

    @PostMapping
    public InventoryItem createItem(@RequestBody InventoryItem item) {
        if (item.getStatus() == null) item.setStatus("In Stock");
        if (item.getIssuedQuantity() == null) item.setIssuedQuantity(0);
        if (item.getReturnedQuantity() == null) item.setReturnedQuantity(0);
        return inventoryRepo.save(item);
    }

    @PutMapping("/{id}")
    public ResponseEntity<InventoryItem> updateItem(@PathVariable Long id, @RequestBody InventoryItem updated) {
        return inventoryRepo.findById(id).map(i -> {
            i.setItemName(updated.getItemName());
            i.setCategory(updated.getCategory());
            i.setQuantity(updated.getQuantity());
            i.setUnit(updated.getUnit());
            i.setWarehouse(updated.getWarehouse());
            i.setEstimatedValue(updated.getEstimatedValue());
            i.setStatus(updated.getStatus());
            i.setIssuedQuantity(updated.getIssuedQuantity());
            i.setIssuedTo(updated.getIssuedTo());
            i.setIssueDate(updated.getIssueDate());
            i.setReturnedQuantity(updated.getReturnedQuantity());
            i.setReturnDate(updated.getReturnDate());
            i.setReturnCondition(updated.getReturnCondition());
            return ResponseEntity.ok(inventoryRepo.save(i));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        if (inventoryRepo.existsById(id)) {
            inventoryRepo.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
