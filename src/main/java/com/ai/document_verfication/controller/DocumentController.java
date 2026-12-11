package com.ai.document_verfication.controller;




import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.ai.document_verfication.Entity.Document;
import com.ai.document_verfication.Service.DocumentService;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping(
        value = "/upload/{applicationId}",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    @ResponseStatus(HttpStatus.CREATED)
    public Document uploadDocument(
            @PathVariable Long applicationId,
            @RequestParam("file") MultipartFile file,
            @RequestParam("documentType") String documentType
    ) throws IOException {

        System.out.println("UPLOAD CONTROLLER REACHED");
        System.out.println("Application ID: " + applicationId);
        System.out.println("File: " + file.getOriginalFilename());
        System.out.println("Document Type: " + documentType);

        return documentService.uploadDocument(
                applicationId, file, documentType
        );
    }

    @GetMapping("/application/{applicationId}")
    public List<Document> getDocumentsByApplicationId(
            @PathVariable Long applicationId) {
        return documentService.getDocumentsByApplicationId(applicationId);
    }

    @PutMapping("/{documentId}/verify")
    public Document updateVerificationStatus(
            @PathVariable Long documentId,
            @RequestParam("status") String status) {
        return documentService.updateVerificationStatus(documentId, status);
    }
    @PutMapping("/{documentId}/authenticity-check")
    public Document checkAuthenticity(
            @PathVariable Long documentId) throws IOException {

        return documentService.checkDocumentAuthenticity(documentId);
    }
    @GetMapping("/{documentId}/download")
    public ResponseEntity<Resource> downloadDocument(
            @PathVariable Long documentId) throws IOException {

        Resource resource = documentService.downloadDocument(documentId);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(
                    HttpHeaders.CONTENT_DISPOSITION,
                    "attachment; filename=\"" + resource.getFilename() + "\""
                )
                .body(resource);
    }
}


