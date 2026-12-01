package org.launchcode.staywell.repositories;

import org.launchcode.staywell.models.WellnessGoal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WellnessGoalRepository extends JpaRepository<WellnessGoal, Integer> {
}
