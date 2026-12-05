package org.launchcode.staywell.config;

import org.launchcode.staywell.models.WellnessGoal;
import org.launchcode.staywell.repositories.WellnessGoalRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Order(1)
public class WellnessGoalDataLoader implements CommandLineRunner {

    private final WellnessGoalRepository wellnessGoalRepository;

    public WellnessGoalDataLoader(WellnessGoalRepository wellnessGoalRepository) {
        this.wellnessGoalRepository = wellnessGoalRepository;
    }

    @Override
    public void run(String... args) {
        // Add initial wellness goals to the database if they don't already exist
        if (wellnessGoalRepository.count() == 0) {
            wellnessGoalRepository.saveAll(List.of(
                    new WellnessGoal("Boost Energy", "Improve daily energy levels"),
                    new WellnessGoal("Sleep Better", "Improve sleep quality"),
                    new WellnessGoal("Reduce Stress", "Manage daily stress"),
                    new WellnessGoal("Build Strength", "Improve physical strength"),
                    new WellnessGoal("Improve Digestion", "Support digestive health")
            ));
        }
    }
}