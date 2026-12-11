package com.ai.document_verfication.Service;




import com.ai.document_verfication.Repository.RiskAssessmentRepository;
import com.ai.document_verfication.Entity.RiskAssessment;
import com.ai.document_verfication.Validation.DocumentValidationService;
import com.ai.document_verfication.Entity.Application;
import com.ai.document_verfication.Entity.Document;
import com.ai.document_verfication.Repository.ApplicationRepository;
import com.ai.document_verfication.Repository.DocumentRepository;
import com.ai.document_verfication.Repository.ComplianceRepository;
import com.ai.document_verfication.compilance.ComplianceRule;
import com.ai.document_verfication.dto.RiskAssessmentResponse;


import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@Service
public class RiskAssessmentService {

	private final RiskAssessmentRepository riskAssessmentRepository;
    private final ApplicationRepository applicationRepository;
    private final DocumentRepository documentRepository;
    private final ComplianceRepository complianceRepository;
    private final DocumentValidationService validationService;

    public RiskAssessmentService(
            ApplicationRepository applicationRepository,
            DocumentRepository documentRepository,
            ComplianceRepository complianceRepository,
            DocumentValidationService validationService,
            RiskAssessmentRepository riskAssessmentRepository) {

        this.applicationRepository = applicationRepository;
        this.documentRepository = documentRepository;
        this.complianceRepository = complianceRepository;
        this.validationService = validationService;
        this.riskAssessmentRepository = riskAssessmentRepository;
    }

    public RiskAssessmentResponse assessApplication(Long applicationId) {

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() ->
                        new RuntimeException("Application not found"));

        List<Document> documents =
                documentRepository.findByApplicationId(applicationId);

        List<ComplianceRule> rules =
                complianceRepository.findByApplicationType(
                        application.getApplicationType());

        List<String> uploadedTypes = new ArrayList<>();

        for (Document document : documents) {
            if (document.getDocumentType() != null) {
                uploadedTypes.add(
                        document.getDocumentType().trim().toUpperCase());
            }
        }

        // 1. Check mandatory documents

        List<String> missingDocuments = new ArrayList<>();

        for (ComplianceRule rule : rules) {

            if (rule.isMandatory()
                    && rule.getRequiredDocument() != null) {

                String requiredType =
                        rule.getRequiredDocument().trim().toUpperCase();

                if (!uploadedTypes.contains(requiredType)
                        && !missingDocuments.contains(requiredType)) {

                    missingDocuments.add(requiredType);
                }
            }
        }

        // 2. Calculate risk

        int riskScore = 0;
        List<String> reasons = new ArrayList<>();

        if (!missingDocuments.isEmpty()) {

            riskScore += missingDocuments.size() * 15;

            reasons.add(
                    "Mandatory documents missing: " + missingDocuments);
        }

        for (Document document : documents) {

            String authenticity = document.getAuthenticityStatus();
            String verification = document.getVerificationStatus();

            // File integrity check

            if ("TAMPERED".equalsIgnoreCase(authenticity)) {

                riskScore += 50;

                reasons.add(
                        "Document " + document.getId()
                                + " failed the file integrity check");

            } else if (authenticity == null
                    || "NOT_CHECKED".equalsIgnoreCase(authenticity)) {

                riskScore += 10;

                reasons.add(
                        "Document " + document.getId()
                                + " has not completed its integrity check");
            }

            // Verification status check

            if ("REJECTED".equalsIgnoreCase(verification)) {

                riskScore += 25;

                reasons.add(
                        "Document " + document.getId() + " was rejected");

            } else if ("NEEDS_REVIEW".equalsIgnoreCase(verification)) {

                riskScore += 15;

                reasons.add(
                        "Document " + document.getId()
                                + " requires manual review");

            } else if (verification == null
                    || "PENDING".equalsIgnoreCase(verification)) {

                riskScore += 5;

                reasons.add(
                        "Document " + document.getId()
                                + " is awaiting verification");
            }

            // Identity consistency check

            String identityResult =
                    validationService.validateIdentityConsistency(
                            application.getApplicantName(),
                            document);

            if ("IDENTITY_MISMATCH".equals(identityResult)) {

                riskScore += 30;

                reasons.add(
                        "Applicant name does not match identity document "
                                + document.getId());

            } else if ("NEEDS_REVIEW".equals(identityResult)) {

                reasons.add(
                        "Identity document " + document.getId()
                                + " requires manual review because OCR text "
                                + "or applicant information is unavailable");
            }
        }

        // 3. Limit score

        riskScore = Math.min(riskScore, 100);

        // 4. Determine risk level

        String riskLevel;

        if (riskScore >= 60) {
            riskLevel = "HIGH_RISK";
        } else if (riskScore >= 30) {
            riskLevel = "MEDIUM_RISK";
        } else {
            riskLevel = "LOW_RISK";
        }

        if (reasons.isEmpty()) {
            reasons.add("No risk indicators found in the current checks");
        }

        // 5. Return result

        RiskAssessment assessment = new RiskAssessment();

        assessment.setApplicationId(applicationId);
        assessment.setRiskScore(riskScore);
        assessment.setRiskLevel(riskLevel);
        assessment.setUploadedDocumentCount(documents.size());

        riskAssessmentRepository.save(assessment);

        return new RiskAssessmentResponse(
                applicationId,
                riskScore,
                riskLevel,
                documents.size(),
                missingDocuments,
                reasons
        
        );
    }
    @GetMapping("/history/{applicationId}")
    public List<RiskAssessment> getRiskHistory(
            @PathVariable Long applicationId) {

        return riskAssessmentRepository
                .findByApplicationIdOrderByAssessedAtDesc(applicationId);
    }

    // Preserve the old endpoint method

    public String assessRisk(
            int mismatchCount,
            int missingDocumentCount) {

        if (mismatchCount < 0 || missingDocumentCount < 0) {
            throw new IllegalArgumentException(
                    "Counts cannot be negative");
        }

        int riskScore =
                (mismatchCount * 20) + (missingDocumentCount * 10);

        if (riskScore >= 60) {
            return "HIGH_RISK";
        } else if (riskScore >= 30) {
            return "MEDIUM_RISK";
        } else {
            return "LOW_RISK";
        }
    }
}


