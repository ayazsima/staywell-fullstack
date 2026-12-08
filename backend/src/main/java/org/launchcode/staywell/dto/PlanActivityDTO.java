package org.launchcode.staywell.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import org.launchcode.staywell.models.PlanActivity;

@JsonPropertyOrder({"id", "suggestionId", "title", "completed"})
public class PlanActivityDTO {

    private final Integer id;
    private final Integer suggestionId;
    private final String title;
    private final boolean completed;

    public PlanActivityDTO(PlanActivity planActivity) {
        this.id = planActivity.getId();
        this.suggestionId = planActivity.getSuggestion().getId();
        this.title = planActivity.getSuggestion().getTitle();
        this.completed = planActivity.isCompleted();
    }

    public Integer getId() {
        return id;
    }

    public Integer getSuggestionId() {
        return suggestionId;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }
}