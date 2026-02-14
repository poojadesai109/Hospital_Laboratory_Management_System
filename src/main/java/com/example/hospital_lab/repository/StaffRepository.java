package com.example.hospital_lab.repository;

import com.example.hospital_lab.model.Staff;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StaffRepository extends JpaRepository<Staff, Long> {
}
