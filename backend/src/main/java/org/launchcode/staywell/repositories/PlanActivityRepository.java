package org.launchcode.staywell.repositories;

import org.launchcode.staywell.models.PlanActivity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanActivityRepository extends JpaRepository<PlanActivity, Integer> {
}
