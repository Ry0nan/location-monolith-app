package com.ryo9locationapp.ryo9locationmonolithapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "capitals")
public class Capital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double area;
    private Long population;
    private String flag;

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

    // Updated getter for Double
    public Double getArea() {
        return area;
    }

    // Updated setter for Double
    public void setArea(Double area) {
        this.area = area;
    }

    // Updated getter for Long
    public Long getPopulation() {
        return population;
    }

    // Updated setter for Long
    public void setPopulation(Long population) {
        this.population = population;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }
}