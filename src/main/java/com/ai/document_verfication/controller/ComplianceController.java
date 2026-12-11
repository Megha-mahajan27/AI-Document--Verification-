package com.ai.document_verfication.controller;



import com.ai.document_verfication.Service.ComplianceService;
import com.ai.document_verfication.compilance.ComplianceRule;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compliance")
public class ComplianceController {

    private final ComplianceService complianceService;

    public ComplianceController(ComplianceService complianceService) {
        this.complianceService = complianceService;
    }

    // Add a compliance rule
    @PostMapping("/rules")
    public ComplianceRule saveRule(@RequestBody ComplianceRule rule) {
        return complianceService.saveRule(rule);
    }

    // Get all compliance rules
    @GetMapping("/rules")
    public List<ComplianceRule> getAllRules() {
        return complianceService.getAllRules();
    }

    // Check uploaded documents
    @PostMapping("/check")
    public List<String> checkDocuments(
            @RequestParam String applicationType,
            @RequestBody List<String> uploadedDocuments) {

        return complianceService.checkDocuments(
                applicationType, uploadedDocuments);
    }
}

