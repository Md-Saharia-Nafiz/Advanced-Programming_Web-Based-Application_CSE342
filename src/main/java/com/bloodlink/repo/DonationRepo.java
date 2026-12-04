package com.bloodlink.repo;

import com.bloodlink.model.Donation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DonationRepo extends JpaRepository<Donation, Long> {
}
