package com.ngo.management.controller;

import com.ngo.management.model.AssetRecord;
import com.ngo.management.repository.AssetRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/assets")
@CrossOrigin(origins = "*")
public class AssetController {

    private final AssetRepository assetRepo;

    public AssetController(AssetRepository assetRepo) {
        this.assetRepo = assetRepo;
    }

    @GetMapping
    public List<AssetRecord> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category) {
        List<AssetRecord> list = assetRepo.findAll();
        return list.stream()
                .filter(a -> category == null || category.equalsIgnoreCase("All") || a.getCategory().equalsIgnoreCase(category))
                .filter(a -> search == null || search.isBlank() ||
                        a.getAssetName().toLowerCase().contains(search.toLowerCase()) ||
                        a.getCategory().toLowerCase().contains(search.toLowerCase()) ||
                        (a.getAssetTag() != null && a.getAssetTag().toLowerCase().contains(search.toLowerCase())) ||
                        (a.getSerialNumber() != null && a.getSerialNumber().toLowerCase().contains(search.toLowerCase())))
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssetRecord> getById(@PathVariable Long id) {
        return assetRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public AssetRecord create(@RequestBody AssetRecord asset) {
        if (asset.getPurchaseDate() == null) {
            asset.setPurchaseDate(LocalDate.now());
        }
        if (asset.getAssetTag() == null || asset.getAssetTag().isBlank()) {
            asset.setAssetTag("AST-" + (System.currentTimeMillis() % 10000));
        }
        if (asset.getStatus() == null) {
            asset.setStatus("Active");
        }
        return assetRepo.save(asset);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AssetRecord> update(@PathVariable Long id, @RequestBody AssetRecord details) {
        return assetRepo.findById(id).map(a -> {
            a.setAssetTag(details.getAssetTag());
            a.setAssetName(details.getAssetName());
            a.setCategory(details.getCategory());
            a.setSerialNumber(details.getSerialNumber());
            a.setLocation(details.getLocation());
            a.setAssignedTo(details.getAssignedTo());
            a.setPurchaseDate(details.getPurchaseDate() != null ? details.getPurchaseDate() : a.getPurchaseDate());
            a.setPurchasePrice(details.getPurchasePrice());
            a.setCurrentValuation(details.getCurrentValuation());
            a.setDepreciationRate(details.getDepreciationRate());
            a.setDepreciationMethod(details.getDepreciationMethod());
            a.setLastMaintenanceDate(details.getLastMaintenanceDate());
            a.setNextMaintenanceDate(details.getNextMaintenanceDate());
            a.setMaintenanceVendor(details.getMaintenanceVendor());
            a.setMaintenanceCost(details.getMaintenanceCost());
            a.setConditionStatus(details.getConditionStatus());
            a.setStatus(details.getStatus());
            return ResponseEntity.ok(assetRepo.save(a));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        assetRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
