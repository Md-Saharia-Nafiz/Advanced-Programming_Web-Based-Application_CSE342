package com.bloodlink.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "donations")
public class Donation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(optional = false)
    public Donor donor;

    public LocalDate donationDate = LocalDate.now();

    public String hospital = "";

    public int bags = 1;

    @Column(length = 2000)
    public String notes = "";
}
