package org.launchcode.staywell.services;

import org.launchcode.staywell.dto.PlanActivityDTO;
import org.launchcode.staywell.dto.SavedPlanRequestDTO;
import org.launchcode.staywell.dto.SavedPlanResponseDTO;
import org.launchcode.staywell.models.PlanActivity;
import org.launchcode.staywell.models.SavedPlan;
import org.launchcode.staywell.models.WellnessGoal;
import org.launchcode.staywell.repositories.PlanActivityRepository;
import org.launchcode.staywell.repositories.SavedPlanRepository;
import org.launchcode.staywell.repositories.SuggestionRepository;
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
    private final PlanActivityRepository planActivityRepository;
    private final SuggestionRepository suggestionRepository;

    public SavedPlanService(
            SavedPlanRepository savedPlanRepository,
            WellnessGoalRepository wellnessGoalRepository,
            PlanActivityRepository planActivityRepository,
            SuggestionRepository suggestionRepository) {

        this.savedPlanRepository = savedPlanRepository;
        this.wellnessGoalRepository = wellnessGoalRepository;
        this.planActivityRepository = planActivityRepository;
        this.suggestionRepository = suggestionRepository;
    }

    public SavedPlanResponseDTO createSavedPlan(SavedPlanRequestDTO request) {

        validateName(request.getName());

        Integer goalId = request.getGoalId();
        Integer duration = request.getDurationMinutes();

        if (goalId == null || goalId <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid goal ID");
        }

        if (duration == null || !List.of(5, 15, 30).contains(duration)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid duration");
        }

        WellnessGoal goal = wellnessGoalRepository.findById(goalId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Wellness goal not found"));

        SavedPlan savedPlan = new SavedPlan(
                goal, request.getName().trim(), duration);

        savedPlanRepository.save(savedPlan);

        List<PlanActivity> activities = suggestionRepository
                .findByWellnessGoalIdAndCategoryAndDurationMinutes(
                        goalId, "ACTIVITY", duration)
                .stream()
                .map(suggestion -> new PlanActivity(savedPlan, suggestion))
                .toList();

        planActivityRepository.saveAll(activities);

        return toResponseDTO(savedPlan);
    }

    public List<SavedPlanResponseDTO> getAllSavedPlans() {
        return savedPlanRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public SavedPlanResponseDTO getSavedPlanById(Integer id) {
        return toResponseDTO(findSavedPlan(id));
    }

    public SavedPlanResponseDTO updateSavedPlan(Integer id, String name) {

        validateName(name);

        SavedPlan savedPlan = findSavedPlan(id);
        savedPlan.setName(name.trim());

        savedPlanRepository.save(savedPlan);

        return toResponseDTO(savedPlan);
    }

    public void deleteSavedPlan(Integer id) {

        SavedPlan savedPlan = findSavedPlan(id);

        planActivityRepository.deleteBySavedPlanId(id);
        savedPlanRepository.delete(savedPlan);
    }

    public PlanActivityDTO updateActivityStatus(Integer planId, Integer activityId, Boolean completed) {

        findSavedPlan(planId);

        if (activityId == null || activityId <= 0 || completed == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid activity or status");
        }

        PlanActivity activity = planActivityRepository
                .findByIdAndSavedPlanId(activityId, planId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Activity not found"));

        activity.setCompleted(completed);

        return new PlanActivityDTO(planActivityRepository.save(activity));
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

    private SavedPlanResponseDTO toResponseDTO(SavedPlan savedPlan) {

        List<PlanActivityDTO> activities = planActivityRepository
                .findBySavedPlanId(savedPlan.getId())
                .stream()
                .map(PlanActivityDTO::new)
                .toList();

        return new SavedPlanResponseDTO(savedPlan, activities);
    }
}