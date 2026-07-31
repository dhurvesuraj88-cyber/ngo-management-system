package com.ngo.asset.service;

import java.util.List;

import com.ngo.asset.entity.AssetCategoryMaster;

public interface AssetCategoryService {

    AssetCategoryMaster create(AssetCategoryMaster category);

    AssetCategoryMaster update(Long id, AssetCategoryMaster category);

    AssetCategoryMaster getById(Long id);

    List<AssetCategoryMaster> getAll();

    void delete(Long id);

}