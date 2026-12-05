package org.launchcode.staywell.repositories;

import org.launchcode.staywell.models.Suggestion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SuggestionRepository extends JpaRepository<Suggestion, Integer> {

    List<Suggestion> findByWellnessGoalIdAndCategory(
            Integer goalId, String category);

    List<Suggestion> findByWellnessGoalIdAndCategoryAndDurationMinutes(
            Integer goalId, String category, Integer durationMinutes);
    
}
