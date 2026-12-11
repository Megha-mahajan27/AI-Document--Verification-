package com.ai.document_verfication.Service;



import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ai.document_verfication.Entity.Application;
import com.ai.document_verfication.Repository.ApplicationRepository;
import com.ai.document_verfication.dto.ApplicationRequest;
import com.ai.document_verfication.dto.ApplicationResponse;

@Service("ocrApplicationService")
public class ApplicationService {

    private final ApplicationRepository applicationRepository;

    public ApplicationService(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    // Create application
    public ApplicationResponse createApplication(ApplicationRequest request) {

        Application application = new Application();

        application.setApplicantName(request.getApplicantName());
        application.setEmail(request.getEmail());
        application.setApplicationType(request.getApplicationType());

        Application savedApplication =
                applicationRepository.save(application);

        return convertToResponse(savedApplication);
    }

    // Get all applications
    public List<ApplicationResponse> getAllApplications() {

        return applicationRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // Get application by ID
    public ApplicationResponse getApplicationById(Long id) {

        Application application = applicationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Application not found with ID: " + id));

        return convertToResponse(application);
    }

    // Convert Entity to DTO
    private ApplicationResponse convertToResponse(Application application) {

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


