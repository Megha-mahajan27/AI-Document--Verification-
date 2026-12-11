package com.ai.document_verfication.controller;



import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.access.prepost.PreAuthorize;

import com.ai.document_verfication.dto.ApplicationRequest;
import com.ai.document_verfication.dto.ApplicationResponse;
import com.ai.document_verfication.ocr.ApplicationService;
import com.ai.document_verfication.Service.DocumentService;
import com.ai.document_verfication.Entity.Document;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService service;
    private final DocumentService documentService;

    public ApplicationController(
            ApplicationService service,
            DocumentService documentService) {

        this.service = service;
        this.documentService = documentService;
    }

    // Create application - ADMIN and USER
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApplicationResponse createApplication(
            @Valid @RequestBody ApplicationRequest request) {

        return service.createApplication(request);
    }

    // Get all applications - ADMIN only
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<ApplicationResponse> getAllApplications() {

        return service.getAllApplications();
    }

    // Get application by ID - ADMIN only
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ApplicationResponse getApplicationById(
            @PathVariable Long id) {

        return service.getApplicationById(id);
    }

    // Verify document - ADMIN only
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{documentId}/verify")
    public ResponseEntity<Document> updateVerificationStatus(
            @PathVariable Long documentId,
            @RequestParam String status) {

        Document updatedDocument =
                documentService.updateVerificationStatus(
                        documentId, status);

        return ResponseEntity.ok(updatedDocument);
    }
}


