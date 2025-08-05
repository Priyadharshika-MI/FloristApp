package com.florist.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "florists")
public class Florist {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    @Column(nullable = false)
    private String name;
    
    @NotBlank(message = "Flower specialties are required")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String flowerSpecialties;
    
    @NotNull(message = "Experience is required")
    @Positive(message = "Experience must be positive")
    @Column(nullable = false)
    private Integer experience;
    
    @NotBlank(message = "Store location is required")
    @Column(nullable = false)
    private String storeLocation;
    
    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "\\+91[0-9]{10}", message = "Phone number must start with +91 and be exactly 13 characters")
    @Column(nullable = false, unique = true)
    private String phoneNumber;
    
    // Constructors
    public Florist() {}
    
    public Florist(String name, String flowerSpecialties, Integer experience, String storeLocation, String phoneNumber) {
        this.name = name;
        this.flowerSpecialties = flowerSpecialties;
        this.experience = experience;
        this.storeLocation = storeLocation;
        this.phoneNumber = phoneNumber;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getFlowerSpecialties() {
        return flowerSpecialties;
    }
    
    public void setFlowerSpecialties(String flowerSpecialties) {
        this.flowerSpecialties = flowerSpecialties;
    }
    
    public Integer getExperience() {
        return experience;
    }
    
    public void setExperience(Integer experience) {
        this.experience = experience;
    }
    
    public String getStoreLocation() {
        return storeLocation;
    }
    
    public void setStoreLocation(String storeLocation) {
        this.storeLocation = storeLocation;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
