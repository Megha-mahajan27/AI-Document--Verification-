package com.ai.document_verfication.dto;


import java.time.LocalDateTime;

public class ApplicationResponse {

    private Long id;
    private String applicantName;
    private String email;
    private String applicationType;
    private String status;
    private LocalDateTime createdAt;

    public ApplicationResponse(Long id, String applicantName,
                               String email, String applicationType,
                               String status, LocalDateTime createdAt) {

        this.id = id;
        this.applicantName = applicantName;
        this.email = email;
        this.applicationType = applicationType;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public String getEmail() {
        return email;
    }

    public String getApplicationType() {
        return applicationType;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}