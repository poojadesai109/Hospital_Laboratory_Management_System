package com.example.hospital_lab.repository;

import com.example.hospital_lab.model.LabTest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LabTestRepository extends JpaRepository<LabTest, Long> {
}
