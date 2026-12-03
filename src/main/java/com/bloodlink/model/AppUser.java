package com.bloodlink.model;

import jakarta.persistence.*;

@Entity
@Table(name = "app_users")
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(unique = true, nullable = false)
    public String username;

    @Column(name = "full_name")
    public String fullName;

    @Column(nullable = false)
    public String password;

    public String role = "Staff";
}