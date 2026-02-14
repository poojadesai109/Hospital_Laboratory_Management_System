package com.example.hospital_lab.service;

import com.example.hospital_lab.model.Patient;
import com.example.hospital_lab.model.LabTest;
import com.example.hospital_lab.repository.PatientRepository;
import com.example.hospital_lab.repository.LabTestRepository;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final LabTestRepository labTestRepository;

    public PatientService(PatientRepository patientRepository,
                          LabTestRepository labTestRepository) {
        this.patientRepository = patientRepository;
        this.labTestRepository = labTestRepository;
    }

    // 🔹 get patient by ID
    public Optional<Patient> findById(Long id) {
        return patientRepository.findById(id);
    }

    // 🔹 get all patients
    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    // 🔹 save patient with labTestId
    public Patient save(Patient patient, Long labTestId) {
        LabTest test = labTestRepository.findById(labTestId).orElse(null);
        patient.setLabTest(test);
        return patientRepository.save(patient);
    }

    // 🔹 delete patient
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }
}