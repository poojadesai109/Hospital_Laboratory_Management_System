package com.example.hospital_lab.controller;

import com.example.hospital_lab.model.*;
import com.example.hospital_lab.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/samples")
@CrossOrigin
public class SampleCollectionController {

    @Autowired
    private SampleCollectionRepository sampleRepo;

    @Autowired
    private PatientRepository patientRepo;

    @Autowired
    private LabTestRepository labTestRepo;

   


    // ---------------- ADD SAMPLE ----------------
    @PostMapping
    public ResponseEntity<?> addSample(@RequestBody SampleCollection sample) {

        Patient patient = patientRepo.findById(sample.getPatient().getId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        LabTest labTest = labTestRepo.findById(sample.getLabTest().getId())
                .orElseThrow(() -> new RuntimeException("Lab Test not found"));

        sample.setPatient(patient);
        sample.setLabTest(labTest);
        sample.setCollectionDate(LocalDate.now());

        SampleCollection saved = sampleRepo.save(sample);
        return ResponseEntity.ok(saved);
    }


    // ---------------- UPDATE SAMPLE + AUTO ALERT ----------------
    @PutMapping("/{id}")
    public ResponseEntity<?> updateSample(
            @PathVariable Long id,
            @RequestBody Map<String, Object> data) {

        return sampleRepo.findById(id).map(sample -> {

            // Update result value
            if (data.containsKey("resultValue")) {
                sample.setResultValue(Double.parseDouble(data.get("resultValue").toString()));
            }

            // Update status
            if (data.containsKey("status")) {
                sample.setStatus(data.get("status").toString());
            }

            // Update remarks
            if (data.containsKey("remarks")) {
                sample.setRemarks(data.get("remarks").toString());
            }

            // Fetch LabTest limits
            LabTest test = sample.getLabTest();
            if (test != null && sample.getResultValue() != null) {

                double lower = test.getLowerLimit();
                double upper = test.getUpperLimit();
                double value = sample.getResultValue();

                // Auto-status check
                if (value < lower || value > upper) {

    sample.setStatus("Abnormal");

    
}
else {
                    sample.setStatus("Normal");
                }
            }

            SampleCollection saved = sampleRepo.save(sample);
            return ResponseEntity.ok(saved);

        }).orElse(ResponseEntity.notFound().build());
    }


    // ---------------- GET SAMPLE BY ID ----------------
    @GetMapping("/{id}")
    public ResponseEntity<?> getSampleById(@PathVariable Long id) {
        return sampleRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    // ---------------- GET ALL SAMPLES ----------------
    @GetMapping
    public List<SampleCollection> getAll() {
        return sampleRepo.findAll();
    }


    // ---------------- DELETE SAMPLE ----------------
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSample(@PathVariable Long id) {

        if (!sampleRepo.existsById(id)) {
            return ResponseEntity.status(404).body("Sample not found");
        }

        sampleRepo.deleteById(id);
        return ResponseEntity.ok("Sample deleted successfully");
    }
}
