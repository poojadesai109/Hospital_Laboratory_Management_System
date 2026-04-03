package com.example.hospital_lab.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "lab_tests")
public class LabTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String testName;
    private String description;
    private Double cost;
    private Double lowerLimit;
    private Double upperLimit;

    // 🔥 Relationship with SampleCollection
    @OneToMany(mappedBy = "labTest", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("labTest")
    private List<SampleCollection> samples = new ArrayList<>();

    // Constructors
    public LabTest() {
    }

    public LabTest(Long id, String testName, String description, Double cost, Double lowerLimit, Double upperLimit) {
        this.id = id;
        this.testName = testName;
        this.description = description;
        this.cost = cost;
        this.lowerLimit = lowerLimit;
        this.upperLimit = upperLimit;
    }

    // GETTERS & SETTERS
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTestName() {
        return testName;
    }

    public void setTestName(String testName) {
        this.testName = testName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public Double getLowerLimit() {
        return lowerLimit;
    }

    public void setLowerLimit(Double lowerLimit) {
        this.lowerLimit = lowerLimit;
    }

    public Double getUpperLimit() {
        return upperLimit;
    }

    public void setUpperLimit(Double upperLimit) {
        this.upperLimit = upperLimit;
    }

    public List<SampleCollection> getSamples() {
        return samples;
    }

    public void setSamples(List<SampleCollection> samples) {
        this.samples = samples;
    }
}