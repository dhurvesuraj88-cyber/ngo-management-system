package com.ngo.inventory.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.inventory.entity.AssetRegister;
import com.ngo.inventory.enums.AssetCondition;
import com.ngo.inventory.enums.AssetStatus;
import com.ngo.inventory.enums.AssetType;

@Repository
public interface AssetRegisterRepository extends JpaRepository<AssetRegister, Long> {

    Optional<AssetRegister> findByAssetTag(String assetTag);

    Optional<AssetRegister> findBySerialNumber(String serialNumber);

    List<AssetRegister> findByAssetType(AssetType assetType);

    List<AssetRegister> findByAssetStatus(AssetStatus assetStatus);

    List<AssetRegister> findByAssetCondition(AssetCondition assetCondition);

    List<AssetRegister> findByAssignedTo(String assignedTo);

    boolean existsByAssetTag(String assetTag);

    boolean existsBySerialNumber(String serialNumber);

}