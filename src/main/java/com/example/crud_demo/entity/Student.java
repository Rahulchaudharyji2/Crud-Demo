package com.example.crud_demo.entity;

// Entity aur Id annotation use karne ke liye import karna zaroori hai
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // Isse ye class DB table ban jayegi
public class Student {
    @Id // Primary key hai
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto increment hoga
    private Long id;

    private String name; // Naam ka column
    private String city; // City ka column

    // Getters aur setters zaroori hain (yeh IDE se bhi generate ho sakte hain)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
}
