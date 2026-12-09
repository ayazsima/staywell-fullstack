package org.launchcode.staywell.controllers;

import jakarta.validation.Valid;
import org.launchcode.staywell.dto.SupportRequestDTO;
import org.launchcode.staywell.services.SupportRequestService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/support")
public class SupportRequestController {

    private final SupportRequestService supportRequestService;

    public SupportRequestController(SupportRequestService supportRequestService) {
        this.supportRequestService = supportRequestService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> createSupportRequest(@Valid @RequestBody SupportRequestDTO request) {

        supportRequestService.createSupportRequest(request);

        return Map.of("message", "Your request has been submitted.");
    }
}