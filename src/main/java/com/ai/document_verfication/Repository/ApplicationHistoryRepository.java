package com.ai.document_verfication.Repository;




import com.ai.document_verfication.Entity.ApplicationDecisionHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationHistoryRepository
        extends JpaRepository<ApplicationDecisionHistory, Long> {

    List<ApplicationDecisionHistory> findByApplicationId(Long applicationId);
}

