package com.ai.document_verfication.Service;




import com.ai.document_verfication.Entity.AuditLog;
import com.ai.document_verfication.Repository.AuditRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuditService {

    private final AuditRepository auditRepository;

    public AuditService(AuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    public AuditLog recordAction(
            Long applicationId,
            Long documentId,
            String action,
            String description) {

        AuditLog auditLog = new AuditLog();

        auditLog.setApplicationId(applicationId);
        auditLog.setDocumentId(documentId);
        auditLog.setAction(action);
        auditLog.setDescription(description);

        return auditRepository.save(auditLog);
    }

    public List<AuditLog> getAllLogs() {
        return auditRepository.findAll();
    }

    public List<AuditLog> getApplicationHistory(Long applicationId) {
        return auditRepository.findByApplicationId(applicationId);
    }

    public List<AuditLog> getDocumentHistory(Long documentId) {
        return auditRepository.findByDocumentId(documentId);
    }
}
