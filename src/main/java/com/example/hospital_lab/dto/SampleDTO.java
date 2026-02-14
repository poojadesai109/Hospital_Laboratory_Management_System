package com.example.hospital_lab.dto;

import java.time.LocalDateTime;

public class SampleDTO {
    private Long id;
    private Long patientId;
    private String status; // e.g., COLLECTED, PENDING, TESTED
    private LocalDateTime collectedAt;
    // getters & setters
    public SampleDTO() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCollectedAt() { return collectedAt; }
    public void setCollectedAt(LocalDateTime collectedAt) { this.collectedAt = collectedAt; }
}