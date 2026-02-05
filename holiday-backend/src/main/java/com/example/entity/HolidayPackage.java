package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data  // Lombok for getters/setters
public class HolidayPackage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private String inclusions;  // e.g., "Hotel,Meals" (comma-separated)
    private String activities;  // e.g., "Sightseeing,Hiking"
}