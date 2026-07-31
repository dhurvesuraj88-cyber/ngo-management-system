package com.ngo.asset.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.ngo.asset.entity.AssetCategoryMaster;
import com.ngo.asset.service.AssetCategoryService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/asset-categories")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AssetCategoryController {


    private final AssetCategoryService service;



    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AssetCategoryMaster create(
            @RequestBody AssetCategoryMaster category){

        return service.create(category);
    }



    @GetMapping
    public List<AssetCategoryMaster> getAll(){

        return service.getAll();
    }



    @GetMapping("/{id}")
    public AssetCategoryMaster getById(
            @PathVariable Long id){

        return service.getById(id);
    }



    @PutMapping("/{id}")
    public AssetCategoryMaster update(
            @PathVariable Long id,
            @RequestBody AssetCategoryMaster category){

        return service.update(id, category);
    }



    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable Long id){

        service.delete(id);
    }

}