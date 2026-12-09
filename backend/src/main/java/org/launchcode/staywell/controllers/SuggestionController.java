package org.launchcode.staywell.controllers;

import org.launchcode.staywell.dto.SuggestionDTO;
import org.launchcode.staywell.services.SuggestionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/suggestions")
public class SuggestionController {

    private final SuggestionService suggestionService;

    public SuggestionController(SuggestionService suggestionService) {
        this.suggestionService = suggestionService;
    }

    @GetMapping("/habits")
    public List<SuggestionDTO> getHabits(@RequestParam Integer goalId) {

        return suggestionService.getHabits(goalId)
                .stream()
                .map(SuggestionDTO::new)
                .toList();
    }

    @GetMapping("/activities")
    public List<SuggestionDTO> getActivities(@RequestParam Integer goalId, @RequestParam Integer durationMinutes) {

        return suggestionService.getActivities(goalId, durationMinutes)
                .stream()
                .map(SuggestionDTO::new)
                .toList();
    }

    @GetMapping("/supplements")
    public List<SuggestionDTO> getSupplements(@RequestParam Integer goalId) {

        return suggestionService.getSupplements(goalId)
                .stream()
                .map(SuggestionDTO::new)
                .toList();
    }

}
