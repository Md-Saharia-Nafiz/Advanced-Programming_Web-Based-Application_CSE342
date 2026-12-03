package com.bloodlink.model;

import jakarta.persistence.*;

@Entity
@Table(name = "hospitals")
public class Hospital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(unique = true, nullable = false)
    public String name;

    public String area = "";
    public String address = "";
    public String phone = "";
    public String type = "Private";
    @Column(length = 500)
    public String website = "";
}
