package org.launchcode.staywell.repositories;

import org.launchcode.staywell.models.PlanActivity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlanActivityRepository extends JpaRepository<PlanActivity, Integer> {

    List<PlanActivity> findBySavedPlanId(Integer savedPlanId);

    void deleteBySavedPlanId(Integer savedPlanId);
}
