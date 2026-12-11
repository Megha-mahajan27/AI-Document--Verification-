package com.ai.document_verfication.Validation;



import org.springframework.stereotype.Service;

import com.ai.document_verfication.Entity.Document;

import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

@Service
public class DocumentValidationService {

    public String generateFileHash(String filePath) {

        try {
            File file = new File(filePath);

            if (!file.exists() || !file.isFile()) {
                throw new RuntimeException("Document file not found");
            }

            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            try (FileInputStream inputStream =
                         new FileInputStream(file)) {

                byte[] buffer = new byte[8192];
                int bytesRead;

                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    digest.update(buffer, 0, bytesRead);
                }
            }

            byte[] hashBytes = digest.digest();

            StringBuilder result = new StringBuilder();

            for (byte b : hashBytes) {
                result.append(String.format("%02x", b));
            }

            return result.toString();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Unable to generate document hash: "
                            + e.getMessage(), e);
        }
    }

    public String validateDocument(
            String applicantName,
            String email,
            String extractedText) {

        if (extractedText == null || extractedText.trim().isEmpty()) {
            return "NEEDS_REVIEW";
        }

        String text = extractedText.toLowerCase();

        boolean nameFound = applicantName != null
                && !applicantName.trim().isEmpty()
                && text.contains(applicantName.toLowerCase().trim());

        boolean emailFound = email != null
                && !email.trim().isEmpty()
                && text.contains(email.toLowerCase().trim());

        if (nameFound && emailFound) {
            return "VERIFIED";
        }

        if (!nameFound && !emailFound) {
            return "REJECTED";
        }

        return "NEEDS_REVIEW";
    }

    public String verifyFileIntegrity(Document document) {

        if (document == null || document.getFilePath() == null) {
            return "INVALID_DOCUMENT";
        }

        String storedHash = document.getFileHash();

        if (storedHash == null || storedHash.trim().isEmpty()) {
            return "HASH_NOT_AVAILABLE";
        }

        String currentHash = generateFileHash(document.getFilePath());

        if (storedHash.equalsIgnoreCase(currentHash)) {
            return "INTEGRITY_VERIFIED";
        }

        return "POSSIBLE_TAMPERING";
    }

    public String validateIdentityConsistency(
            String applicantName,
            Document document) {

        if (applicantName == null
                || applicantName.trim().isEmpty()
                || document == null
                || document.getExtractedText() == null
                || document.getExtractedText().trim().isEmpty()) {

            return "NEEDS_REVIEW";
        }

        String documentType = document.getDocumentType();

        if (documentType == null
                || !documentType.toUpperCase().contains("IDENTITY")) {

            return "NOT_APPLICABLE";
        }

        String extractedText =
                document.getExtractedText().toLowerCase();

        String expectedName =
                applicantName.trim().toLowerCase();

        if (extractedText.contains(expectedName)) {
            return "IDENTITY_MATCHED";
        }

        return "IDENTITY_MISMATCH";
    }
}



