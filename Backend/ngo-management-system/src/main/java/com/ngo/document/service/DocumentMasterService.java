package com.ngo.document.service;

import java.util.List;

import com.ngo.document.entity.DocumentMaster;

public interface DocumentMasterService {

    DocumentMaster saveDocument(DocumentMaster document);

    List<DocumentMaster> getAllDocuments();

    DocumentMaster getDocumentById(Integer documentId);

    List<DocumentMaster> getDocumentsByCategory(Integer categoryId);

    DocumentMaster updateDocument(Integer documentId, DocumentMaster document);

    void deleteDocument(Integer documentId);

}