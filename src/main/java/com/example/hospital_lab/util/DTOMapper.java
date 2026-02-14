package com.example.hospital_lab.util;

import com.example.hospital_lab.dto.PatientDTO;
import com.example.hospital_lab.model.Patient;

public class DTOMapper {

    public static PatientDTO toPatientDTO(Patient p) {
        if (p == null) return null;
        PatientDTO dto = new PatientDTO();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setAge(p.getAge());
        dto.setGender(p.getGender());
        dto.setContact(p.getContact());
        if (p.getLabTest() != null) dto.setLabTestId(p.getLabTest().getId());
        return dto;
    }

    public static Patient toPatientEntity(PatientDTO dto) {
        if (dto == null) return null;
        Patient p = new Patient();
        p.setId(dto.getId());
        p.setName(dto.getName());
        p.setAge(dto.getAge());
        p.setGender(dto.getGender());
        p.setContact(dto.getContact());
        // labTest mapping should be handled in service where you can fetch LabTest by id
        return p;
    }
}