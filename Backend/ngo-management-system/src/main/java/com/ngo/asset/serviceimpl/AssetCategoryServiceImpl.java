package com.ngo.asset.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.asset.entity.AssetCategoryMaster;

import com.ngo.asset.repository.AssetCategoryRepository;
import com.ngo.asset.service.AssetCategoryService;
import com.ngo.exception.DuplicateResourceException;
import com.ngo.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AssetCategoryServiceImpl implements AssetCategoryService {

    private final AssetCategoryRepository repository;


    @Override
    public AssetCategoryMaster create(AssetCategoryMaster category) {

        if (repository.existsByCategoryName(category.getCategoryName())) {

            throw new DuplicateResourceException(
                    "Asset category already exists");
        }

        return repository.save(category);
    }


    @Override
    public AssetCategoryMaster update(Long id, AssetCategoryMaster category) {

        AssetCategoryMaster existing =
                repository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                        "Asset category not found with id : " + id));


        // Updating only allowed fields
        existing.setCategoryName(category.getCategoryName());

        existing.setDescription(category.getDescription());

        existing.setStatus(category.getStatus());

        existing.setUpdatedBy(category.getUpdatedBy());


        return repository.save(existing);
    }


    @Override
    public AssetCategoryMaster getById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                        "Asset category not found with id : " + id));
    }


    @Override
    public List<AssetCategoryMaster> getAll() {

        return repository.findAll();
    }


    @Override
    public void delete(Long id) {

        AssetCategoryMaster category =
                repository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                        "Asset category not found with id : " + id));


        repository.delete(category);
    }

}