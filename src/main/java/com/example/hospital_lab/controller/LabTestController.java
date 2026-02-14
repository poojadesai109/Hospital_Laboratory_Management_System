package com.example.hospital_lab.controller;

import com.example.hospital_lab.model.LabTest;
import com.example.hospital_lab.repository.LabTestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/labtests")
@CrossOrigin
public class LabTestController {

    @Autowired
    private LabTestRepository repo;

    @PostMapping
    public ResponseEntity<?> addTest(@RequestBody LabTest test) {
        if (test.getLowerLimit() == null) test.setLowerLimit(0.0);
        if (test.getUpperLimit() == null) test.setUpperLimit(9999.0);

        LabTest saved = repo.save(test);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<LabTest>> getAllTests() {
        return ResponseEntity.ok(repo.findAll());
    }

    // GET BY ID — simple Optional check to avoid generics mismatch
    @GetMapping("/{id}")
    public ResponseEntity<?> getTest(@PathVariable Long id) {
        Optional<LabTest> opt = repo.findById(id);
        if (opt.isPresent()) {
            return ResponseEntity.ok(opt.get());
        } else {
            return ResponseEntity.status(404).body("Test not found");
        }
    }

    // UPDATE — use Optional, return ResponseEntity with consistent types
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTest(@PathVariable Long id, @RequestBody LabTest updated) {
        Optional<LabTest> opt = repo.findById(id);
        if (opt.isEmpty()) {
            return ResponseEntity.status(404).body("Test not found");
        }

        LabTest existing = opt.get();
        existing.setTestName(updated.getTestName());
        existing.setDescription(updated.getDescription());
        existing.setCost(updated.getCost());

        if (updated.getLowerLimit() != null) existing.setLowerLimit(updated.getLowerLimit());
        if (updated.getUpperLimit() != null) existing.setUpperLimit(updated.getUpperLimit());

        LabTest saved = repo.save(existing);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteLabTest(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.status(404).body("Lab test not found");
        }
        repo.deleteById(id);
        return ResponseEntity.ok("Lab test deleted successfully");
    }
}
