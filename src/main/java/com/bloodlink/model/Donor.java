package com.bloodlink.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "donors")
public class Donor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(unique = true)
    public String donorCode;

    @Column(nullable = false)
    public String name;

    @Column(nullable = false)
    public String phone;

    public String email = "";

    @Column(nullable = false)
    public String bloodGroup;

    public String gender = "Prefer not to say";
    public LocalDate dob;

    @Column(nullable = false)
    public String area;

    public String address = "";
    public LocalDate lastDonation;
    public String availability = "Available";
    public String emergencyContact = "";
    public LocalDate createdAt = LocalDate.now();

    @PrePersist
    void onPrePersist() {
        if (createdAt == null) {
            createdAt = LocalDate.now();
        }
    }
}
