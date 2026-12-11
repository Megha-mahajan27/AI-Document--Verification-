package com.ai.document_verfication.Repository;





import com.ai.document_verfication.Entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditRepository extends JpaRepository<AuditLog, Long> {

    List<AuditLog> findByApplicationId(Long applicationId);

    List<AuditLog> findByDocumentId(Long documentId);
}


