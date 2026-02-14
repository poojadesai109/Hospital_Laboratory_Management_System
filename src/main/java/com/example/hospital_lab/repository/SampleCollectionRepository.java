package com.example.hospital_lab.repository;

import com.example.hospital_lab.model.SampleCollection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SampleCollectionRepository extends JpaRepository<SampleCollection, Long> {

    // 🔍 Search by patient's name (case-insensitive)
    @Query("SELECT s FROM SampleCollection s WHERE LOWER(s.patient.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<SampleCollection> findByPatientNameContainingIgnoreCase(@Param("name") String name);

    // 🔍 Search by sample status (case-insensitive)
    List<SampleCollection> findByStatusIgnoreCase(String status);
}
