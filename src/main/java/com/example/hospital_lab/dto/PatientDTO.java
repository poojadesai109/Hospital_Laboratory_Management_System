package com.example.hospital_lab.dto;

public class PatientDTO {
    private Long id;
    private String name;
    private Integer age;
    private String gender;
    private String contact;
    private Long labTestId; // optional - chosen test id
    // constructors
    public PatientDTO() {}
    public PatientDTO(Long id, String name, Integer age, String gender, String contact, Long labTestId) {
        this.id = id; this.name = name; this.age = age; this.gender = gender; this.contact = contact; this.labTestId = labTestId;
    }
    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
    public Long getLabTestId() { return labTestId; }
    public void setLabTestId(Long labTestId) { this.labTestId = labTestId; }
}