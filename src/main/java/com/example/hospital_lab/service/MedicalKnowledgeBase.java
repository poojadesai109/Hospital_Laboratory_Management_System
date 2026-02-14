package com.example.hospital_lab.service;

import com.example.hospital_lab.model.Diseaseinfo;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class MedicalKnowledgeBase {

    private List<Diseaseinfo> knowledgeBase = new ArrayList<>();

    @PostConstruct
    public void loadKnowledgeBase() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream input = getClass().getClassLoader().getResourceAsStream("medical_knowledge.json");

            if (input == null) {
                System.out.println("ERROR: medical_knowledge.json NOT FOUND IN RESOURCES!");
                return;
            }

            knowledgeBase = mapper.readValue(input, new TypeReference<List<Diseaseinfo>>() {});
            System.out.println("Medical Knowledge Base Loaded: " + knowledgeBase.size() + " entries");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Diseaseinfo> findPossibleDiseases(String symptomsInput) {
        String[] words = symptomsInput.toLowerCase().split("[ ,]+");

        return knowledgeBase.stream()
                .filter(entry -> {
                    long matches = entry.getSymptoms()
                            .stream()
                            .filter(sym -> Arrays.asList(words).contains(sym.toLowerCase()))
                            .count();
                    return matches >= 1;  // at least 1 symptom match
                })
                .sorted((a, b) -> {
                    long aMatch = countMatches(a.getSymptoms(), words);
                    long bMatch = countMatches(b.getSymptoms(), words);
                    return Long.compare(bMatch, aMatch);
                })
                .collect(Collectors.toList());
    }

    private long countMatches(List<String> symptoms, String[] words) {
        return symptoms.stream()
                .filter(sym -> Arrays.asList(words).contains(sym.toLowerCase()))
                .count();
    }
}
