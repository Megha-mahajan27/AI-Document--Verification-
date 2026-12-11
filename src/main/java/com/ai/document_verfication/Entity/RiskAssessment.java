package com.ai.document_verfication.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "risk_assessments")
public class RiskAssessment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long applicationId;

    private int riskScore;

    private String riskLevel;

    private int uploadedDocumentCount;

    private LocalDateTime assessedAt;

    public RiskAssessment() {
    }

    @PrePersist
    public void onCreate() {
        assessedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public int getRiskScore() {
        return riskScore;
    }

    public void setRiskScore(int riskScore) {
        this.riskScore = riskScore;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public int getUploadedDocumentCount() {
        return uploadedDocumentCount;
    }

    public void setUploadedDocumentCount(int uploadedDocumentCount) {
        this.uploadedDocumentCount = uploadedDocumentCount;
    }

    public LocalDateTime getAssessedAt() {
        return assessedAt;
    }
}
