package com.ai.document_verfication.Service;



import com.ai.document_verfication.Entity.Application;
import com.ai.document_verfication.Entity.ApplicationDecisionHistory;
import com.ai.document_verfication.Repository.ApplicationRepository;
import com.ai.document_verfication.Repository.ApplicationHistoryRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@Service
public class ApplicationDecisionService {

    private final ApplicationRepository applicationRepository;
    private final ApplicationHistoryRepository historyRepository;

    public ApplicationDecisionService(
            ApplicationRepository applicationRepository,
            ApplicationHistoryRepository historyRepository) {

        this.applicationRepository = applicationRepository;
        this.historyRepository = historyRepository;
    }

    @Transactional
    public Application approveApplication(Long id, String reason) {
        return makeDecision(id, reason, "APPROVED");
    }

    @Transactional
    public Application rejectApplication(Long id, String reason) {
        return makeDecision(id, reason, "REJECTED");
    }

    private Application makeDecision(
            Long id, String reason, String newStatus) {

        Application application = applicationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Application not found"));

        String previousStatus = application.getStatus();

        if ("APPROVED".equals(previousStatus)
                || "REJECTED".equals(previousStatus)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Application already has a final decision"
            );
        }

        LocalDateTime decisionTime = LocalDateTime.now();

        application.setStatus(newStatus);
        application.setDecisionReason(reason);
        application.setDecisionAt(decisionTime);

        Application savedApplication =
                applicationRepository.save(application);

        ApplicationDecisionHistory history =
                new ApplicationDecisionHistory();

        history.setApplicationId(id);
        history.setPreviousStatus(previousStatus);
        history.setNewStatus(newStatus);
        history.setDecisionReason(reason);
        history.setDecidedBy("ADMIN");
        history.setDecisionAt(decisionTime);

        ApplicationDecisionHistory savedHistory =
                historyRepository.save(history);

        System.out.println("HISTORY SAVED. ID: "
                + savedHistory.getId());

        return savedApplication;
    }
}


