package com.bloodlink.repo;

import com.bloodlink.model.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface DonorRepo extends JpaRepository<Donor, Long> {

    long countByAvailability(String availability);

    List<Donor> findByNameContainingIgnoreCaseOrPhoneContainingIgnoreCaseOrDonorCodeContainingIgnoreCase(String n, String p, String c);

    List<Donor> findByBloodGroupAndAreaContainingIgnoreCaseAndAvailability(String g, String a, String v);

}
