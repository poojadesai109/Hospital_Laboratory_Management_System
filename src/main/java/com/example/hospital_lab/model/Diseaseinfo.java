package com.example.hospital_lab.model;

import java.util.List;

public class Diseaseinfo {

    private List<String> possibleDiseases;
    private List<String> symptoms;
    private List<String> recommendedTests;
    private String recommendedDoctor;

    public Diseaseinfo() {}

    public Diseaseinfo(List<String> possibleDiseases, List<String> symptoms,
                       List<String> recommendedTests, String recommendedDoctor) {
        this.possibleDiseases = possibleDiseases;
        this.symptoms = symptoms;
        this.recommendedTests = recommendedTests;
        this.recommendedDoctor = recommendedDoctor;
    }

    public List<String> getPossibleDiseases() {
        return possibleDiseases;
    }

    public void setPossibleDiseases(List<String> possibleDiseases) {
        this.possibleDiseases = possibleDiseases;
    }

    public List<String> getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(List<String> symptoms) {
        this.symptoms = symptoms;
    }

    public List<String> getRecommendedTests() {
        return recommendedTests;
    }

    public void setRecommendedTests(List<String> recommendedTests) {
        this.recommendedTests = recommendedTests;
    }

    public String getRecommendedDoctor() {
        return recommendedDoctor;
    }

    public void setRecommendedDoctor(String recommendedDoctor) {
        this.recommendedDoctor = recommendedDoctor;
    }
}
