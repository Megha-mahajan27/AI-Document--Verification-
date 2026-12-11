package com.ai.document_verfication.Repository;




import org.springframework.data.jpa.repository.JpaRepository;

import com.ai.document_verfication.compilance.ComplianceRule;

import java.util.List;

public interface ComplianceRepository
        extends JpaRepository<ComplianceRule, Long> {

    List<ComplianceRule> findByApplicationType(String applicationType);
}