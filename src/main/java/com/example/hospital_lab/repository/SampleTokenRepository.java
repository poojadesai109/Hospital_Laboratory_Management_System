package com.example.hospital_lab.repository;

import com.example.hospital_lab.model.SampleToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SampleTokenRepository extends JpaRepository<SampleToken, Long> {
}
