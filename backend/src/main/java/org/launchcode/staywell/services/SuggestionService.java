package org.launchcode.staywell.services;

import org.launchcode.staywell.models.Suggestion;
import org.launchcode.staywell.repositories.SuggestionRepository;
import org.launchcode.staywell.repositories.WellnessGoalRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SuggestionService {
    private final SuggestionRepository suggestionRepository;
    private final WellnessGoalRepository wellnessGoalRepository;

    public SuggestionService(SuggestionRepository suggestionRepository,WellnessGoalRepository wellnessGoalRepository) {
        this.suggestionRepository = suggestionRepository;
        this.wellnessGoalRepository = wellnessGoalRepository;
    }

    public List<Suggestion> getHabits(Integer goalId) {
        validateGoal(goalId);
        return suggestionRepository
                .findByWellnessGoalIdAndCategory(goalId, "HABIT");
    }

    public List<Suggestion> getActivities(Integer goalId, Integer durationMinutes) {
        validateGoal(goalId);
        validateDuration(durationMinutes);

        return suggestionRepository
                .findByWellnessGoalIdAndCategoryAndDurationMinutes(
                        goalId, "ACTIVITY", durationMinutes);
    }

    public List<Suggestion> getSupplements(Integer goalId) {
        validateGoal(goalId);

        return suggestionRepository
                .findByWellnessGoalIdAndCategory(goalId, "SUPPLEMENT");
    }

    private void validateGoal(Integer goalId) {
        if (goalId == null || goalId <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Goal ID must be a positive number");
        }

        if (!wellnessGoalRepository.existsById(goalId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Wellness goal not found");
        }
    }

    private void validateDuration(Integer durationMinutes) {
        if (durationMinutes == null ||
                !List.of(5, 15, 30).contains(durationMinutes)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Duration must be 5, 15, or 30 minutes");
        }
    }
}
