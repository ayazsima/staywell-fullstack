package org.launchcode.staywell.repositories;

import org.launchcode.staywell.models.PlanActivity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PlanActivityRepository extends JpaRepository<PlanActivity, Integer> {

    List<PlanActivity> findBySavedPlanId(Integer savedPlanId);

    void deleteBySavedPlanId(Integer savedPlanId);

    Optional<PlanActivity> findByIdAndSavedPlanId(Integer id, Integer savedPlanId);
}
