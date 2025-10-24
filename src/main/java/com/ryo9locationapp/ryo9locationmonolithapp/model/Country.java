package com.ryo9locationapp.ryo9locationmonolithapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "countries")
public class Country {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String language;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "capital_id", referencedColumnName = "id")
    private Capital capital;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    public Capital getCapital() { return capital; }
    public void setCapital(Capital capital) { this.capital = capital; }
}