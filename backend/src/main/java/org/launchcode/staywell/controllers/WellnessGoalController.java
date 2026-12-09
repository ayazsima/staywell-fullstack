package org.launchcode.staywell.controllers;

import org.launchcode.staywell.models.WellnessGoal;
import org.launchcode.staywell.services.WellnessGoalService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/goals")
public class WellnessGoalController {

    private final WellnessGoalService wellnessGoalService;

    public WellnessGoalController(WellnessGoalService wellnessGoalService) {
        this.wellnessGoalService = wellnessGoalService;
    }

    @GetMapping
    public List<WellnessGoal> getAllWellnessGoals() {
        return wellnessGoalService.getAllWellnessGoals();
    }
}
