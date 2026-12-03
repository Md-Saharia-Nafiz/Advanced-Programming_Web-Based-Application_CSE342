package com.bloodlink.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "blood_requests")
public class BloodRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(unique = true)
    public String requestCode;

    @Column(nullable = false)
    public String patientName;

    @Column(nullable = false)
    public String bloodGroup;

    @Column(nullable = false)
    public String area;

    @Column(nullable = false)
    public String hospital;

    public int bags = 1;

    public LocalDate neededDate;

    @Column(nullable = false)
    public String contact;

    public String priority = "Normal";

    public String status = "Pending";

    @Column(length = 2000)
    public String notes = "";

    public LocalDate createdAt = LocalDate.now();

    @PrePersist
    void code() {
        if (createdAt == null) {
            createdAt = LocalDate.now();
        }
    }
}
