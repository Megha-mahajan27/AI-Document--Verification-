package com.ai.document_verfication.controller;




import com.ai.document_verfication.Entity.ApplicationDecisionHistory;
import com.ai.document_verfication.Repository.ApplicationHistoryRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/application-history")
public class ApplicationHistoryController {

    private final ApplicationHistoryRepository historyRepository;

    public ApplicationHistoryController(
            ApplicationHistoryRepository historyRepository) {

        this.historyRepository = historyRepository;
    }

    @GetMapping("/{applicationId}")
    public List<ApplicationDecisionHistory> getApplicationHistory(
            @PathVariable Long applicationId) {

        return historyRepository.findByApplicationId(applicationId);
    }
}
