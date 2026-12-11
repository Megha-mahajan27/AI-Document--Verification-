package com.ai.document_verfication.dto;


import java.util.List;

public class RiskAssessmentResponse {

    private Long applicationId;
    private int riskScore;
    private String riskLevel;
    private int uploadedDocumentCount;
    private List<String> missingDocuments;
    private List<String> reasons;

    public RiskAssessmentResponse() {
    }

    public RiskAssessmentResponse(
            Long applicationId,
            int riskScore,
            String riskLevel,
            int uploadedDocumentCount,
            List<String> missingDocuments,
            List<String> reasons) {

        this.applicationId = applicationId;
        this.riskScore = riskScore;
        this.riskLevel = riskLevel;
        this.uploadedDocumentCount = uploadedDocumentCount;
        this.missingDocuments = missingDocuments;
        this.reasons = reasons;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public int getRiskScore() {
        return riskScore;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public int getUploadedDocumentCount() {
        return uploadedDocumentCount;
    }

    public List<String> getMissingDocuments() {
        return missingDocuments;
    }

    public List<String> getReasons() {
        return reasons;
    }
}