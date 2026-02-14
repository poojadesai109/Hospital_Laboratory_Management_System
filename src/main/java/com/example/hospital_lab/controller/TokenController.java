package com.example.hospital_lab.controller;

import com.example.hospital_lab.model.SampleToken;
import com.example.hospital_lab.repository.SampleTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/tokens")
@CrossOrigin("*")
public class TokenController {

    @Autowired
    private SampleTokenRepository sampleTokenRepository;

    // GET ALL
    @GetMapping
    public List<SampleToken> getAllTokens() {
        return sampleTokenRepository.findAll();
    }

    // CREATE TOKEN
    @PostMapping("/generate")
    public SampleToken generateToken(@RequestBody SampleToken request) {
        SampleToken token = new SampleToken();

        token.setTokenNumber("TKN-" + System.currentTimeMillis());
        token.setPatientId(request.getPatientId());
        token.setTestNames(request.getTestNames());
        token.setGeneratedAt(LocalDateTime.now());
        token.setStatus("Pending");

        return sampleTokenRepository.save(token);
    }

    // UPDATE STATUS
    @PutMapping("/status/{id}")
    public SampleToken updateStatus(@PathVariable Long id, @RequestParam String status) {
        SampleToken token = sampleTokenRepository.findById(id).orElse(null);

        if (token == null) return null;

        token.setStatus(status);
        return sampleTokenRepository.save(token);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public void deleteToken(@PathVariable Long id) {
        sampleTokenRepository.deleteById(id);
    }
}
