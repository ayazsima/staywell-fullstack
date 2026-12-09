package org.launchcode.staywell.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import org.launchcode.staywell.models.SavedPlan;

import java.time.LocalDateTime;
import java.util.List;

@JsonPropertyOrder({"id", "goalId", "goalName", "name", "durationMinutes", "createdAt", "activities"})
public class SavedPlanResponseDTO {

    private final Integer id;
    private final Integer goalId;
    private final String goalName;
    private final String name;
    private final Integer durationMinutes;
    private final LocalDateTime createdAt;
    private final List<PlanActivityDTO> activities;

    public SavedPlanResponseDTO(SavedPlan savedPlan, List<PlanActivityDTO> activities) {
        this.id = savedPlan.getId();
        this.goalId = savedPlan.getWellnessGoal().getId();
        this.goalName = savedPlan.getWellnessGoal().getName();
        this.name = savedPlan.getName();
        this.durationMinutes = savedPlan.getDurationMinutes();
        this.createdAt = savedPlan.getCreatedAt();
        this.activities = activities;
    }

    public Integer getId() {
        return id;
    }

    public Integer getGoalId() {
        return goalId;
    }

    public String getGoalName() {
        return goalName;
    }

    public String getName() {
        return name;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<PlanActivityDTO> getActivities() {
        return activities;
    }
}
