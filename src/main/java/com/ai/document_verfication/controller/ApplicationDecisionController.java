package com.ai.document_verfication.controller;




import com.ai.document_verfication.Entity.Application;
import com.ai.document_verfication.Service.ApplicationDecisionService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/applications")
public class ApplicationDecisionController {

    private final ApplicationDecisionService decisionService;

    public ApplicationDecisionController(
            ApplicationDecisionService decisionService) {
        this.decisionService = decisionService;
    }

    @PutMapping("/{id}/approve")
    public Application approveApplication(
            @PathVariable Long id,
            @RequestParam String reason) {

        return decisionService.approveApplication(id, reason);
    }

    @PutMapping("/{id}/reject")
    public Application rejectApplication(
            @PathVariable Long id,
            @RequestParam String reason) {

        return decisionService.rejectApplication(id, reason);
    }
}

