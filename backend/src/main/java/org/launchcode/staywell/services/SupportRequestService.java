package org.launchcode.staywell.services;

import org.launchcode.staywell.dto.SupportRequestDTO;
import org.launchcode.staywell.models.SupportRequest;
import org.launchcode.staywell.repositories.SupportRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SupportRequestService {

    private final SupportRequestRepository supportRequestRepository;

    public SupportRequestService(
            SupportRequestRepository supportRequestRepository) {
        this.supportRequestRepository = supportRequestRepository;
    }


    public void createSupportRequest(SupportRequestDTO request) {

        SupportRequest supportRequest = new SupportRequest(
                request.getName().trim(),
                request.getEmail().trim(),
                request.getTopic(),
                request.getMessage().trim()
        );

        supportRequestRepository.save(supportRequest);
    }
}
