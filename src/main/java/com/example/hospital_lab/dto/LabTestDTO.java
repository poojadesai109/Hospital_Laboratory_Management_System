package com.example.hospital_lab.dto;

public class LabTestDTO {
    private Long id;
    private String testName;
    private String description;
    private Double price;
    // constructors, getters, setters
    public LabTestDTO() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTestName() { return testName; }
    public void setTestName(String testName) { this.testName = testName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}