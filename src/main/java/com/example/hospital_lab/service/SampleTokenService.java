package com.example.hospital_lab.service;

import com.example.hospital_lab.model.SampleToken;
import com.example.hospital_lab.repository.SampleTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SampleTokenService {

    @Autowired
    private SampleTokenRepository tokenRepo;

    public SampleToken generateToken(Long patientId, List<String> testNames) {

        SampleToken token = new SampleToken();
        token.setTokenNumber("TKN" + System.currentTimeMillis());
        token.setPatientId(patientId);
        token.setGeneratedAt(LocalDateTime.now());
        token.setTestNames(String.join(",", testNames));

        return tokenRepo.save(token);
    }

    public List<SampleToken> getAllTokens() {
        return tokenRepo.findAll();
    }
}
