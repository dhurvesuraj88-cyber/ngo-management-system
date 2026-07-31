package com.ngo.asset.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.asset.entity.AssetCategoryMaster;

@Repository
public interface AssetCategoryRepository 
        extends JpaRepository<AssetCategoryMaster, Long> {

    boolean existsByCategoryName(String categoryName);

}