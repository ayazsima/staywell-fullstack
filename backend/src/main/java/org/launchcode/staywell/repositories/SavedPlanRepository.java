package org.launchcode.staywell.repositories;

import org.launchcode.staywell.models.SavedPlan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SavedPlanRepository extends JpaRepository<SavedPlan, Integer> {
}
