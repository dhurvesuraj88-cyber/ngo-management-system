package com.ngo.inventory.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.inventory.entity.AssetRegister;
import com.ngo.inventory.enums.AssetCondition;
import com.ngo.inventory.enums.AssetStatus;
import com.ngo.inventory.enums.AssetType;
import com.ngo.inventory.service.AssetRegisterService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/assets")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AssetRegisterController {

    private final AssetRegisterService service;

    @PostMapping
    public ResponseEntity<AssetRegister> save(@RequestBody AssetRegister asset) {
        return new ResponseEntity<>(service.saveAsset(asset), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<AssetRegister>> getAll() {
        return ResponseEntity.ok(service.getAllAssets());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssetRegister> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getAssetById(id));
    }

    @GetMapping("/tag/{assetTag}")
    public ResponseEntity<AssetRegister> getByTag(@PathVariable String assetTag) {
        return ResponseEntity.ok(service.getAssetByTag(assetTag));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<AssetRegister>> getByType(@PathVariable AssetType type) {
        return ResponseEntity.ok(service.getAssetsByType(type));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<AssetRegister>> getByStatus(@PathVariable AssetStatus status) {
        return ResponseEntity.ok(service.getAssetsByStatus(status));
    }

    @GetMapping("/condition/{condition}")
    public ResponseEntity<List<AssetRegister>> getByCondition(@PathVariable AssetCondition condition) {
        return ResponseEntity.ok(service.getAssetsByCondition(condition));
    }

    @GetMapping("/assigned/{assignedTo}")
    public ResponseEntity<List<AssetRegister>> getByAssignedTo(@PathVariable String assignedTo) {
        return ResponseEntity.ok(service.getAssetsByAssignedTo(assignedTo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AssetRegister> update(@PathVariable Long id,
                                                @RequestBody AssetRegister asset) {
        return ResponseEntity.ok(service.updateAsset(id, asset));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteAsset(id);
        return ResponseEntity.ok("Asset deleted successfully.");
    }
}