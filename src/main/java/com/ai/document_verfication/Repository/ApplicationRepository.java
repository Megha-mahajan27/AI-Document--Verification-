package com.ai.document_verfication.Repository;





import org.springframework.data.jpa.repository.JpaRepository;
import com.ai.document_verfication.Entity.Application;

public interface ApplicationRepository
        extends JpaRepository<Application, Long> {
}
