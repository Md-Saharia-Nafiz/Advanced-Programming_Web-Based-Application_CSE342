package com.bloodlink.repo;

import com.bloodlink.model.ActivityLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActivityRepo extends JpaRepository<ActivityLog, Long> {
}
