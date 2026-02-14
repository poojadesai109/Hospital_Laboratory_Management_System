package com.example.hospital_lab.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin
public class ChatBotController {

    @PostMapping
    public Map<String, String> chat(@RequestBody Map<String, String> body) {

        String msg = body.get("message").toLowerCase();
        String reply = "Sorry, I couldn't understand. Please describe your symptoms.";

        // RULE-BASED HEALTH AI
        if (msg.contains("fever") || msg.contains("body pain")) {
            reply = """
                You may have a viral infection or dengue.
                🧪 Recommended Tests: CBC, Dengue NS1
                👨‍⚕ Doctor: General Physician
                Would you like to book these tests?
            """;
        }
        else if (msg.contains("cough") || msg.contains("cold")) {
            reply = """
                Possible condition: Chest infection.
                🧪 Recommended Tests: Chest X-Ray, CRP Test
                👨‍⚕ Doctor: Pulmonologist
            """;
        }
        else if (msg.contains("headache")) {
            reply = """
                Possible condition: Migraine or tension headache.
                🧪 Recommended Tests: MRI Brain, CBC
                👨‍⚕ Doctor: Neurologist
            """;
        }
        else if (msg.contains("vomit") || msg.contains("nausea")) {
            reply = """
                Possible condition: Food poisoning.
                🧪 Recommended Tests: Electrolyte Test, CBC
                👨‍⚕ Doctor: Gastroenterologist
            """;
        }
        else if (msg.contains("fatigue") || msg.contains("tired")) {
            reply = """
                This may be due to thyroid imbalance.
                🧪 Recommended Tests: Thyroid Profile (TSH, T3, T4)
                👨‍⚕ Doctor: Endocrinologist
            """;
        }

             return Map.of("reply", reply);

    }
}
