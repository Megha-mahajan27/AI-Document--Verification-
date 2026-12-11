package com.ai.document_verfication.Application;



import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class ApplicatrionValidator {

    private final Set<String> allowedTypes = Set.of(
            "SCHOLARSHIP",
            "LOAN",
            "INSURANCE"
    );

    public void validateApplicationType(String applicationType) {

        if (applicationType == null ||
                !allowedTypes.contains(applicationType.toUpperCase())) {

            throw new IllegalArgumentException(
                    "Invalid application type. Allowed types: SCHOLARSHIP, LOAN, INSURANCE"
            );
        }
    }
}
