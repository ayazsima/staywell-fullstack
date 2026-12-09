package org.launchcode.staywell.controllers;

import jakarta.validation.Valid;
import org.launchcode.staywell.dto.PlanActivityDTO;
import org.launchcode.staywell.dto.SavedPlanRequestDTO;
import org.launchcode.staywell.dto.SavedPlanResponseDTO;
import org.launchcode.staywell.services.SavedPlanService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/plans")
public class SavedPlanController {

    private final SavedPlanService savedPlanService;

    public SavedPlanController(SavedPlanService savedPlanService) {
        this.savedPlanService = savedPlanService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SavedPlanResponseDTO createSavedPlan(
            @Valid @RequestBody SavedPlanRequestDTO request) {
        return savedPlanService.createSavedPlan(request);
    }

    @GetMapping
    public List<SavedPlanResponseDTO> getAllSavedPlans() {
        return savedPlanService.getAllSavedPlans();
    }

    @GetMapping("/{id}")
    public SavedPlanResponseDTO getSavedPlanById(@PathVariable Integer id) {
        return savedPlanService.getSavedPlanById(id);
    }

    @PutMapping("/{id}")
    public SavedPlanResponseDTO updateSavedPlan(
            @PathVariable Integer id,
            @RequestBody Map<String, String> request) {
        return savedPlanService.updateSavedPlan(id, request.get("name"));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSavedPlan(@PathVariable Integer id) {
        savedPlanService.deleteSavedPlan(id);
    }

    @PutMapping("/{planId}/activities/{activityId}")
    public PlanActivityDTO updateActivityStatus(
            @PathVariable Integer planId,
            @PathVariable Integer activityId,
            @RequestBody Map<String, Boolean> request) {

        return savedPlanService.updateActivityStatus(
                planId, activityId, request.get("completed"));
    }
}