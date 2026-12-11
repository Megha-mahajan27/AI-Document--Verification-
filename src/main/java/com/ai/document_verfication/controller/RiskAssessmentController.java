package com.ai.document_verfication.controller;




import com.ai.document_verfication.Service.RiskAssessmentService;
import com.ai.document_verfication.Entity.RiskAssessment;
import com.ai.document_verfication.Repository.RiskAssessmentRepository;
import com.ai.document_verfication.dto.RiskAssessmentResponse;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/risk")
public class RiskAssessmentController {

    private final RiskAssessmentService riskAssessmentService;
    private final RiskAssessmentRepository riskAssessmentRepository;

    public RiskAssessmentController(
            RiskAssessmentService riskAssessmentService,
            RiskAssessmentRepository riskAssessmentRepository) {

        this.riskAssessmentService = riskAssessmentService;
        this.riskAssessmentRepository = riskAssessmentRepository;
    }

    @GetMapping("/application/{applicationId}")
    public RiskAssessmentResponse assessApplication(
            @PathVariable Long applicationId) {

        return riskAssessmentService.assessApplication(applicationId);
    }

    @GetMapping("/assess")
    public String assessRisk(
            @RequestParam int mismatchCount,
            @RequestParam int missingDocumentCount) {

        return riskAssessmentService.assessRisk(
                mismatchCount,
                missingDocumentCount);
    }

    @GetMapping("/history/{applicationId}")
    public List<RiskAssessment> getRiskHistory(
            @PathVariable Long applicationId) {

        return riskAssessmentRepository
                .findByApplicationIdOrderByAssessedAtDesc(applicationId);
    }
}


