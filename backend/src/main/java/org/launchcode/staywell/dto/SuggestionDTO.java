package org.launchcode.staywell.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import org.launchcode.staywell.models.Suggestion;
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"id", "title", "category", "description", "durationMinutes", "tip"})
public class SuggestionDTO {

    private final Integer id;
    private final String title;
    private final String description;
    private final String category;
    private final Integer durationMinutes;
    private final String tip;

    public SuggestionDTO(Suggestion suggestion) {
        this.id = suggestion.getId();
        this.title = suggestion.getTitle();
        this.description = suggestion.getDescription();
        this.category = suggestion.getCategory();
        this.durationMinutes = suggestion.getDurationMinutes();
        this.tip = suggestion.getTip();
    }
    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public String getTip() {
        return tip;
    }
}
