package com.pgaccomodation.model;

import jakarta.persistence.*;

@Entity
public class Tenant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tenantId;
 
    private String name;
    private int age;
    private String contactNo;
 
    @OneToOne
    @JoinColumn(name = "pg_id")
    private PGPlace pg; // Nullable if tenant doesn't have a PG
 
    // Getters and setters
}