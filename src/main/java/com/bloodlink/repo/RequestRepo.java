package com.bloodlink.repo;

import com.bloodlink.model.BloodRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RequestRepo extends JpaRepository<BloodRequest, Long> {
}
