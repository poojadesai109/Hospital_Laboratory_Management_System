package com.example.hospital_lab.controller;

import com.example.hospital_lab.model.Doctor;
import com.example.hospital_lab.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin("*")
public class DoctorController {

    @Autowired
    private DoctorRepository doctorRepository;

    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    @PostMapping
    public String addDoctor(@RequestBody Doctor doctor) {
        doctorRepository.save(doctor);
        return "Doctor added successfully";
    }

    @PutMapping("/{id}")
    public String updateDoctor(@PathVariable Long id, @RequestBody Doctor updatedDoctor) {
        return doctorRepository.findById(id)
                .map(doctor -> {
                    doctor.setName(updatedDoctor.getName());
                    doctor.setSpecialization(updatedDoctor.getSpecialization());
                    doctor.setContact(updatedDoctor.getContact());
                    doctor.setEmail(updatedDoctor.getEmail());
                    doctorRepository.save(doctor);
                    return "Doctor updated successfully";
                })
                .orElse("Doctor not found");
    }

    @DeleteMapping("/{id}")
    public String deleteDoctor(@PathVariable Long id) {
        doctorRepository.deleteById(id);
        return "Doctor deleted successfully";
    }
}
