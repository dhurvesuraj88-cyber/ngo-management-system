package com.ngo.document.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.document.entity.DocumentCategory;
import com.ngo.document.repository.DocumentCategoryRepository;
import com.ngo.document.service.DocumentCategoryService;
import com.ngo.exception.DuplicateResourceException;
import com.ngo.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class DocumentCategoryServiceImpl implements DocumentCategoryService {

    private final DocumentCategoryRepository categoryRepository;

    @Override
    public DocumentCategory saveCategory(DocumentCategory category) {

        if (categoryRepository.existsByCategoryName(category.getCategoryName())) {
            throw new DuplicateResourceException(
                    "Category already exists : " + category.getCategoryName());
        }

        return categoryRepository.save(category);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DocumentCategory> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public DocumentCategory getCategoryById(Integer categoryId) {

        return categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found with id : " + categoryId));
    }

    @Override
    public DocumentCategory updateCategory(Integer categoryId,
                                           DocumentCategory category) {

        DocumentCategory existing = categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found with id : " + categoryId));

        if (!existing.getCategoryName().equals(category.getCategoryName())
                && categoryRepository.existsByCategoryName(category.getCategoryName())) {

            throw new DuplicateResourceException(
                    "Category already exists : " + category.getCategoryName());
        }

        existing.setCategoryName(category.getCategoryName());
        existing.setDocumentDescription(category.getDocumentDescription());
        existing.setStatus(category.getStatus());

        return categoryRepository.save(existing);
    }

    @Override
    public void deleteCategory(Integer categoryId) {

        DocumentCategory category = categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found with id : " + categoryId));

        categoryRepository.delete(category);
    }
}