package org.launchcode.staywell.services;

import org.launchcode.staywell.models.WellnessGoal;
import org.launchcode.staywell.repositories.WellnessGoalRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WellnessGoalService {

    private final WellnessGoalRepository wellnessGoalRepository;

    public WellnessGoalService(WellnessGoalRepository wellnessGoalRepository) {
        this.wellnessGoalRepository = wellnessGoalRepository;
    }

    public List<WellnessGoal> getAllWellnessGoals() {
        return wellnessGoalRepository.findAll();
    }

    public Optional<WellnessGoal> getWellnessGoalById(Integer id) {
        return wellnessGoalRepository.findById(id);
    }
}
