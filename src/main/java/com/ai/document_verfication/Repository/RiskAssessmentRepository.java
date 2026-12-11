package com.ai.document_verfication.Repository;




import com.ai.document_verfication.Entity.RiskAssessment;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RiskAssessmentRepository
        extends JpaRepository<RiskAssessment, Long> {

    List<RiskAssessment> findByApplicationIdOrderByAssessedAtDesc(
            Long applicationId);
}
