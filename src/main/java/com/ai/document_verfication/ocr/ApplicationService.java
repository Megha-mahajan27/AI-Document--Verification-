package com.ai.document_verfication.ocr;



import org.springframework.stereotype.Service;

import com.ai.document_verfication.Entity.Application;
import com.ai.document_verfication.Exception.ResourceNotFoundException;
import com.ai.document_verfication.Repository.ApplicationRepository;
import com.ai.document_verfication.dto.ApplicationRequest;
import com.ai.document_verfication.dto.ApplicationResponse;

import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository repository;

    public ApplicationService(ApplicationRepository repository) {
        this.repository = repository;
    }

    public ApplicationResponse createApplication(
            ApplicationRequest request) {

        Application application = new Application();

        application.setApplicantName(request.getApplicantName());
        application.setEmail(request.getEmail());
        application.setApplicationType(request.getApplicationType());

        Application saved = repository.save(application);

        return convertToResponse(saved);
    }

    public List<ApplicationResponse> getAllApplications() {

        return repository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public ApplicationResponse getApplicationById(Long id) {

        Application application = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Application not found: " + id));

        return convertToResponse(application);
    }

    private ApplicationResponse convertToResponse(
            Application application) {

        return new ApplicationResponse(
                application.getId(),
                application.getApplicantName(),
                application.getEmail(),
                application.getApplicationType(),
                application.getStatus(),
                application.getCreatedAt()
        );
    }
}