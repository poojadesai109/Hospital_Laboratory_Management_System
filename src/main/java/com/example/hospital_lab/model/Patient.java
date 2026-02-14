package com.example.hospital_lab.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;
    private String gender;
    private String contact;

    @ManyToOne
    @JoinColumn(name = "lab_test_id")
    @JsonIgnoreProperties("patients")
    private LabTest labTest;

    // 🔥 Add this to avoid circular JSON
    @OneToMany(mappedBy = "patient")
    @JsonIgnoreProperties("patient")
    private List<SampleCollection> samples;

    public Patient() {}

    public Patient(String name, int age, String gender, String contact, LabTest labTest) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
        this.labTest = labTest;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public LabTest getLabTest() { return labTest; }
    public void setLabTest(LabTest labTest) { this.labTest = labTest; }

    public List<SampleCollection> getSamples() { return samples; }
    public void setSamples(List<SampleCollection> samples) { this.samples = samples; }
}
