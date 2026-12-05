package org.launchcode.staywell.services;

import org.launchcode.staywell.models.Suggestion;
import org.launchcode.staywell.repositories.SuggestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SuggestionService {
    private final SuggestionRepository suggestionRepository;

    public SuggestionService(SuggestionRepository suggestionRepository) {
        this.suggestionRepository = suggestionRepository;
    }

    public List<Suggestion> getHabits(Integer goalId) {
        return suggestionRepository
                .findByWellnessGoalIdAndCategory(goalId, "HABIT");
    }

    public List<Suggestion> getActivities(Integer goalId, Integer durationMinutes) {
        return suggestionRepository
                .findByWellnessGoalIdAndCategoryAndDurationMinutes(
                        goalId, "ACTIVITY", durationMinutes);
    }

    public List<Suggestion> getSupplements(Integer goalId) {
        return suggestionRepository
                .findByWellnessGoalIdAndCategory(goalId, "SUPPLEMENT");
    }
}
