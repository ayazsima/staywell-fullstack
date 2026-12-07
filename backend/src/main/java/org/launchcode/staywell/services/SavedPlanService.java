package org.launchcode.staywell.services;

import org.launchcode.staywell.dto.SavedPlanRequestDTO;
import org.launchcode.staywell.dto.SavedPlanResponseDTO;
import org.launchcode.staywell.models.SavedPlan;
import org.launchcode.staywell.models.WellnessGoal;
import org.launchcode.staywell.repositories.SavedPlanRepository;
import org.launchcode.staywell.repositories.WellnessGoalRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class SavedPlanService {

    private final SavedPlanRepository savedPlanRepository;
    private final WellnessGoalRepository wellnessGoalRepository;

    public SavedPlanService(SavedPlanRepository savedPlanRepository,
                            WellnessGoalRepository wellnessGoalRepository) {
        this.savedPlanRepository = savedPlanRepository;
        this.wellnessGoalRepository = wellnessGoalRepository;
    }

    public SavedPlanResponseDTO createSavedPlan(SavedPlanRequestDTO request) {

        validateName(request.getName());

        if (request.getDurationMinutes() == null ||
                !List.of(5, 15, 30).contains(request.getDurationMinutes())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid duration");
        }

        if (request.getGoalId() == null || request.getGoalId() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid goal ID");
        }

        WellnessGoal goal = wellnessGoalRepository
                .findById(request.getGoalId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Wellness goal not found"));

        SavedPlan savedPlan = new SavedPlan(
                goal,
                request.getName().trim(),
                request.getDurationMinutes());

        return new SavedPlanResponseDTO(savedPlanRepository.save(savedPlan));
    }

    public List<SavedPlanResponseDTO> getAllSavedPlans() {
        return savedPlanRepository.findAll()
                .stream()
                .map(SavedPlanResponseDTO::new)
                .toList();
    }

    public SavedPlanResponseDTO getSavedPlanById(Integer id) {
        return new SavedPlanResponseDTO(findSavedPlan(id));
    }

    public SavedPlanResponseDTO updateSavedPlan(Integer id, String name) {
        validateName(name);

        SavedPlan savedPlan = findSavedPlan(id);
        savedPlan.setName(name.trim());

        return new SavedPlanResponseDTO(savedPlanRepository.save(savedPlan));
    }

    public void deleteSavedPlan(Integer id) {
        savedPlanRepository.delete(findSavedPlan(id));
    }

    private SavedPlan findSavedPlan(Integer id) {
        if (id == null || id <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid plan ID");
        }

        return savedPlanRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Saved plan not found"));
    }

    private void validateName(String name) {
        if (name == null || name.isBlank() || name.trim().length() > 255) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid plan name");
        }
    }
}