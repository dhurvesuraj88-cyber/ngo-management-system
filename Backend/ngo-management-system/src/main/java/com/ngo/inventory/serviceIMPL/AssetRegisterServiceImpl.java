package com.ngo.inventory.serviceIMPL;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.exception.DuplicateResourceException;
import com.ngo.exception.ResourceNotFoundException;
import com.ngo.inventory.entity.AssetRegister;
import com.ngo.inventory.enums.AssetCondition;
import com.ngo.inventory.enums.AssetStatus;
import com.ngo.inventory.enums.AssetType;
import com.ngo.inventory.repository.AssetRegisterRepository;
import com.ngo.inventory.service.AssetRegisterService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AssetRegisterServiceImpl implements AssetRegisterService {

    private final AssetRegisterRepository repository;

    @Override
    public AssetRegister saveAsset(AssetRegister asset) {

        if (repository.existsByAssetTag(asset.getAssetTag())) {
            throw new DuplicateResourceException("Asset Tag already exists.");
        }

        if (asset.getSerialNumber() != null &&
                repository.existsBySerialNumber(asset.getSerialNumber())) {
            throw new DuplicateResourceException("Serial Number already exists.");
        }

        return repository.save(asset);
    }

    @Override
    public AssetRegister updateAsset(Long assetId, AssetRegister asset) {

        AssetRegister existing = getAssetById(assetId);

        existing.setInventory(asset.getInventory());
        existing.setAssetType(asset.getAssetType());
        existing.setAssetName(asset.getAssetName());
        existing.setBrand(asset.getBrand());
        existing.setModelNumber(asset.getModelNumber());
        existing.setSerialNumber(asset.getSerialNumber());
        existing.setAssetCondition(asset.getAssetCondition());
        existing.setAssetStatus(asset.getAssetStatus());
        existing.setPurchaseDate(asset.getPurchaseDate());
        existing.setWarrantyExpiryDate(asset.getWarrantyExpiryDate());
        existing.setAssignedTo(asset.getAssignedTo());
        existing.setAssignedDate(asset.getAssignedDate());
        existing.setAssetLocation(asset.getAssetLocation());
        existing.setVendorName(asset.getVendorName());
        existing.setDepreciationRate(asset.getDepreciationRate());
        existing.setRemarks(asset.getRemarks());
        existing.setUpdatedBy(asset.getUpdatedBy());

        return repository.save(existing);
    }

    @Override
    public List<AssetRegister> getAllAssets() {
        return repository.findAll();
    }

    @Override
    public AssetRegister getAssetById(Long assetId) {
        return repository.findById(assetId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Asset not found."));
    }

    @Override
    public AssetRegister getAssetByTag(String assetTag) {
        return repository.findByAssetTag(assetTag)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Asset not found."));
    }

    @Override
    public List<AssetRegister> getAssetsByType(AssetType type) {
        return repository.findByAssetType(type);
    }

    @Override
    public List<AssetRegister> getAssetsByStatus(AssetStatus status) {
        return repository.findByAssetStatus(status);
    }

    @Override
    public List<AssetRegister> getAssetsByCondition(AssetCondition condition) {
        return repository.findByAssetCondition(condition);
    }

    @Override
    public List<AssetRegister> getAssetsByAssignedTo(String assignedTo) {
        return repository.findByAssignedTo(assignedTo);
    }

    @Override
    public void deleteAsset(Long assetId) {

        AssetRegister asset = getAssetById(assetId);

        repository.delete(asset);
    }

}