package org.launchcode.staywell.repositories;

import org.launchcode.staywell.models.WellnessGoal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WellnessGoalRepository extends JpaRepository<WellnessGoal, Integer> {

    Optional<WellnessGoal> findByName(String name);
}
