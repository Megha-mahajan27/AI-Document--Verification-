package com.ai.document_verfication.Service;





import com.ai.document_verfication.Entity.Application;
import com.ai.document_verfication.Entity.Document;
import com.ai.document_verfication.Document.DocumentProcessor;
import com.ai.document_verfication.Repository.ApplicationRepository;
import com.ai.document_verfication.Repository.DocumentRepository;
import com.ai.document_verfication.Validation.DocumentValidationService;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final ApplicationRepository applicationRepository;
    private final DocumentProcessor documentProcessor;
    private final OcrService ocrService;
    private final DocumentValidationService validationService;
    private final AuditService auditService;
    private final DocumentAuthenticityService authenticityService;

    private final Path uploadDirectory =
            Paths.get("uploads").toAbsolutePath().normalize();

    public DocumentService(
            DocumentRepository documentRepository,
            ApplicationRepository applicationRepository,
            DocumentProcessor documentProcessor,
            OcrService ocrService,
            DocumentValidationService validationService,
            AuditService auditService,
            DocumentAuthenticityService authenticityService) {

        this.documentRepository = documentRepository;
        this.applicationRepository = applicationRepository;
        this.documentProcessor = documentProcessor;
        this.ocrService = ocrService;
        this.validationService = validationService;
        this.auditService = auditService;
        this.authenticityService = authenticityService;
    }

    // 1. Upload document with automatic audit logging
    public Document uploadDocument(
            Long applicationId,
            MultipartFile file,
            String documentType) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }

        documentProcessor.validateDocument(file);

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() ->
                        new RuntimeException("Application not found: " + applicationId));

        Files.createDirectories(uploadDirectory);

        String originalName = file.getOriginalFilename();
        String extension = "";

        if (originalName != null && originalName.contains(".")) {
            extension = originalName.substring(originalName.lastIndexOf("."));
        }

        String fileName = UUID.randomUUID() + extension;

        Path filePath = uploadDirectory.resolve(fileName).normalize();

        if (!filePath.startsWith(uploadDirectory)) {
            throw new IllegalArgumentException("Invalid file path");
        }

        Files.copy(file.getInputStream(), filePath);

        String fileHash =
                authenticityService.generateFileHash(filePath.toString());

        String extractedText =
                ocrService.extractText(filePath.toString());

        String verificationStatus =
                validationService.validateDocument(
                        application.getApplicantName(),
                        application.getEmail(),
                        extractedText
                );

        Document document = new Document();

        document.setExtractedText(extractedText);
        document.setFileName(fileName);
        document.setDocumentType(documentType);
        document.setFilePath(filePath.toString());
        document.setApplication(application);
        document.setVerificationStatus(verificationStatus);
        document.setFileHash(fileHash);
        document.setAuthenticityStatus("NOT_CHECKED");

        Document savedDocument = documentRepository.save(document);

        auditService.recordAction(
                applicationId,
                savedDocument.getId(),
                "DOCUMENT_UPLOADED",
                "Document uploaded with type: " + documentType
                        + " and validation result: " + verificationStatus
        );

        return savedDocument;
    }

    // 2. Update verification status with automatic audit logging
    public Document updateVerificationStatus(
            Long documentId,
            String status) {

        Document document = documentRepository.findById(documentId)
                .orElseThrow(() ->
                        new RuntimeException("Document not found"));

        if (!"VERIFIED".equals(status)
                && !"REJECTED".equals(status)
                && !"NEEDS_REVIEW".equals(status)) {

            throw new IllegalArgumentException(
                    "Invalid verification status");
        }

        String oldStatus = document.getVerificationStatus();

        document.setVerificationStatus(status);

        Document updatedDocument = documentRepository.save(document);

        if (!status.equals(oldStatus)) {

            String action;

            if ("VERIFIED".equals(status)) {
                action = "DOCUMENT_VERIFIED";
            } else if ("REJECTED".equals(status)) {
                action = "DOCUMENT_REJECTED";
            } else {
                action = "DOCUMENT_SENT_FOR_REVIEW";
            }

            auditService.recordAction(
                    document.getApplication().getId(),
                    document.getId(),
                    action,
                    "Document status changed from "
                            + oldStatus + " to " + status
            );
        }

        return updatedDocument;
    }

    // 3. Check document authenticity
    public Document checkDocumentAuthenticity(Long documentId)
            throws IOException {

        Document document = documentRepository.findById(documentId)
                .orElseThrow(() ->
                        new RuntimeException("Document not found"));

        String storedHash = document.getFileHash();

        if (storedHash == null || storedHash.isBlank()) {
            throw new IllegalStateException(
                    "Original document hash is missing");
        }

        Path filePath = Paths.get(document.getFilePath())
                .toAbsolutePath()
                .normalize();

        if (!filePath.startsWith(uploadDirectory)) {
            throw new IllegalArgumentException("Invalid file path");
        }

        if (!Files.exists(filePath)) {
            throw new RuntimeException(
                    "Original document file not found");
        }

        String currentHash =
                authenticityService.generateFileHash(filePath.toString());

        String authenticityStatus;

        if (storedHash.equalsIgnoreCase(currentHash)) {
            authenticityStatus = "AUTHENTIC";
        } else {
            authenticityStatus = "TAMPERED";
        }

        document.setAuthenticityStatus(authenticityStatus);

        Document updatedDocument = documentRepository.save(document);

        auditService.recordAction(
                document.getApplication().getId(),
                document.getId(),
                "DOCUMENT_AUTHENTICITY_CHECKED",
                "Document authenticity result: " + authenticityStatus
        );

        return updatedDocument;
    }

    // 4. Download document
    public Resource downloadDocument(Long documentId)
            throws IOException {

        Document document = documentRepository.findById(documentId)
                .orElseThrow(() ->
                        new RuntimeException("Document not found"));

        Path filePath = Paths.get(document.getFilePath())
                .toAbsolutePath()
                .normalize();

        if (!filePath.startsWith(uploadDirectory)) {
            throw new IllegalArgumentException("Invalid file path");
        }

        Resource resource = new UrlResource(filePath.toUri());

        if (!resource.exists() || !resource.isReadable()) {
            throw new RuntimeException("File not found");
        }

        return resource;
    }

    // 5. Get documents by application ID
    public List<Document> getDocumentsByApplicationId(
            Long applicationId) {

        if (!applicationRepository.existsById(applicationId)) {
            throw new RuntimeException("Application not found");
        }

        return documentRepository.findByApplicationId(applicationId);
    }
}




