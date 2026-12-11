package com.ai.document_verfication.Repository;




import org.springframework.data.jpa.repository.JpaRepository;

import com.ai.document_verfication.Entity.Document;

import java.util.List;

public interface DocumentRepository
        extends JpaRepository<Document, Long> {

    List<Document> findByApplicationId(Long applicationId);
}