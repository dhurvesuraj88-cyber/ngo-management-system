package com.ngo.document.service;

import java.util.List;

import com.ngo.document.entity.DocumentCategory;

public interface DocumentCategoryService {

    DocumentCategory saveCategory(DocumentCategory category);

    List<DocumentCategory> getAllCategories();

    DocumentCategory getCategoryById(Integer categoryId);

    DocumentCategory updateCategory(Integer categoryId, DocumentCategory category);

    void deleteCategory(Integer categoryId);
}