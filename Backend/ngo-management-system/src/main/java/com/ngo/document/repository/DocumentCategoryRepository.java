package com.ngo.document.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.document.entity.DocumentCategory;
import com.ngo.document.enums.DocumentCategoryType;

@Repository
public interface DocumentCategoryRepository extends JpaRepository<DocumentCategory, Integer> {

    boolean existsByCategoryName(DocumentCategoryType categoryName);

    Optional<DocumentCategory> findByCategoryName(DocumentCategoryType categoryName);
}