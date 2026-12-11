package com.ai.document_verfication.Service;


import com.ai.document_verfication.compilance.ComplianceRule;
import com.ai.document_verfication.Repository.ComplianceRepository;


import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;

@Service
public class ComplianceService {

    private final ComplianceRepository complianceRepository;

    public ComplianceService(ComplianceRepository complianceRepository) {
        this.complianceRepository = complianceRepository;
    }

    public ComplianceRule saveRule(ComplianceRule rule) {
        return complianceRepository.save(rule);
    }

    public List<ComplianceRule> getAllRules() {
        return complianceRepository.findAll();
    }

    public List<String> checkDocuments(
            String applicationType,
            List<String> uploadedDocuments) {

        List<ComplianceRule> rules =
                complianceRepository.findByApplicationType(applicationType);

        List<String> missingDocuments = new ArrayList<>();

        for (ComplianceRule rule : rules) {

            if (rule.isMandatory()
                    && !uploadedDocuments.contains(
                            rule.getRequiredDocument())) {

                missingDocuments.add(rule.getRequiredDocument());
            }
        }

        return missingDocuments;
    }
}