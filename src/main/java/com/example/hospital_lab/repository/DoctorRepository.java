package com.example.hospital_lab.repository;

import com.example.hospital_lab.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
