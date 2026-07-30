package com.ngo.inventory.service;

import java.util.List;

import com.ngo.inventory.entity.AssetRegister;
import com.ngo.inventory.enums.AssetCondition;
import com.ngo.inventory.enums.AssetStatus;
import com.ngo.inventory.enums.AssetType;

public interface AssetRegisterService {

    AssetRegister saveAsset(AssetRegister asset);

    AssetRegister updateAsset(Long assetId, AssetRegister asset);

    List<AssetRegister> getAllAssets();

    AssetRegister getAssetById(Long assetId);

    AssetRegister getAssetByTag(String assetTag);

    List<AssetRegister> getAssetsByType(AssetType type);

    List<AssetRegister> getAssetsByStatus(AssetStatus status);

    List<AssetRegister> getAssetsByCondition(AssetCondition condition);

    List<AssetRegister> getAssetsByAssignedTo(String assignedTo);

    void deleteAsset(Long assetId);

}