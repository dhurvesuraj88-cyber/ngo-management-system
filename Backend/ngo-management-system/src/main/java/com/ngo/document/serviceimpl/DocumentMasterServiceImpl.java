package com.ngo.document.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.document.entity.DocumentCategory;
import com.ngo.document.entity.DocumentMaster;
import com.ngo.document.repository.DocumentCategoryRepository;
import com.ngo.document.repository.DocumentMasterRepository;
import com.ngo.document.service.DocumentMasterService;
import com.ngo.exception.DuplicateResourceException;
import com.ngo.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class DocumentMasterServiceImpl implements DocumentMasterService {

    private final DocumentMasterRepository documentRepository;
    private final DocumentCategoryRepository categoryRepository;

    @Override
    public DocumentMaster saveDocument(DocumentMaster document) {

        if (documentRepository.existsByDocumentName(document.getDocumentName())) {
            throw new DuplicateResourceException("Document already exists with name : "
                    + document.getDocumentName());
        }

        DocumentCategory category = categoryRepository.findById(
                document.getCategory().getCategoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found"));

        document.setCategory(category);

        return documentRepository.save(document);
    }

    @Override
    public List<DocumentMaster> getAllDocuments() {
        return documentRepository.findAll();
    }

    @Override
    public DocumentMaster getDocumentById(Integer documentId) {

        return documentRepository.findById(documentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Document not found with id : "
                                + documentId));
    }

    @Override
    public List<DocumentMaster> getDocumentsByCategory(Integer categoryId) {

        if (!categoryRepository.existsById(categoryId)) {
            throw new ResourceNotFoundException("Category not found");
        }

        return documentRepository.findByCategoryCategoryId(categoryId);
    }

    @Override
    public DocumentMaster updateDocument(Integer documentId,
                                         DocumentMaster document) {

        DocumentMaster existing = getDocumentById(documentId);

        if (!existing.getDocumentName().equalsIgnoreCase(document.getDocumentName())
                && documentRepository.existsByDocumentName(document.getDocumentName())) {

            throw new DuplicateResourceException("Document name already exists.");
        }

        DocumentCategory category = categoryRepository.findById(
                document.getCategory().getCategoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found"));

        existing.setDocumentName(document.getDocumentName());
        existing.setFileName(document.getFileName());
        existing.setFilePath(document.getFilePath());
        existing.setFileType(document.getFileType());
        existing.setFileSize(document.getFileSize());
        existing.setUploadedBy(document.getUploadedBy());
        existing.setVersionNo(document.getVersionNo());
        existing.setExpiryDate(document.getExpiryDate());
        existing.setRemarks(document.getRemarks());
        existing.setStatus(document.getStatus());
        existing.setCategory(category);

        return documentRepository.save(existing);
    }

    @Override
    public void deleteDocument(Integer documentId) {

        DocumentMaster document = getDocumentById(documentId);

        documentRepository.delete(document);
    }

}