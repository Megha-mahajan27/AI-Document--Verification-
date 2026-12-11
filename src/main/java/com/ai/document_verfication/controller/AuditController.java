package com.ai.document_verfication.controller;




import com.ai.document_verfication.Entity.AuditLog;
import com.ai.document_verfication.Service.AuditService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit")
public class AuditController {

    private final AuditService auditService;

    public AuditController(AuditService auditService) {
        this.auditService = auditService;
    }

    @PostMapping("/record")
    public AuditLog recordAction(@RequestBody AuditLog auditLog) {

        return auditService.recordAction(
                auditLog.getApplicationId(),
                auditLog.getDocumentId(),
                auditLog.getAction(),
                auditLog.getDescription()
        );
    }

    @GetMapping("/all")
    public List<AuditLog> getAllLogs() {
        return auditService.getAllLogs();
    }

    @GetMapping("/application/{applicationId}")
    public List<AuditLog> getApplicationHistory(
            @PathVariable Long applicationId) {

        return auditService.getApplicationHistory(applicationId);
    }

    @GetMapping("/document/{documentId}")
    public List<AuditLog> getDocumentHistory(
            @PathVariable Long documentId) {

        return auditService.getDocumentHistory(documentId);
    }
}
