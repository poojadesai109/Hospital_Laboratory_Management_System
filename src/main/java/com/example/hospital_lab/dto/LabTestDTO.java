package com.example.hospital_lab.dto;

public class LabTestDTO {

    private Long id;
    private String testName;
    private String description;
    private Double price;

    // No-args constructor
    public LabTestDTO() {
    }

    // All-args constructor (optional but useful)
    public LabTestDTO(Long id, String testName, String description, Double price) {
        this.id = id;
        this.testName = testName;
        this.description = description;
        this.price = price;
    }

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

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}