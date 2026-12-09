package org.launchcode.staywell.repositories;

import org.launchcode.staywell.models.SupportRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupportRequestRepository  extends JpaRepository<SupportRequest, Integer> {
}
