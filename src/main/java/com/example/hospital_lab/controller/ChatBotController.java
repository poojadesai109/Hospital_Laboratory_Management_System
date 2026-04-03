package com.example.hospital_lab.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin
public class ChatBotController {

    @GetMapping("/ask")
    public String chat(@RequestParam String message, HttpSession session) {

        String msg = message.toLowerCase();

        Boolean readyToBook = (Boolean) session.getAttribute("readyToBook");
        Boolean waitingForName = (Boolean) session.getAttribute("waitingForName");

        if (readyToBook == null) readyToBook = false;
        if (waitingForName == null) waitingForName = false;

        // ✅ STEP 1 — NEW SYMPTOM → FORCE RESET EVERYTHING
        if (msg.contains("fever") || msg.contains("body pain")
                || msg.contains("cough") || msg.contains("cold")
                || msg.contains("headache")
                || msg.contains("vomit") || msg.contains("nausea")
                || msg.contains("fatigue") || msg.contains("tired")) {

            session.removeAttribute("readyToBook");
            session.removeAttribute("waitingForName");

            session.setAttribute("readyToBook", true);
            session.setAttribute("waitingForName", true);

            return """
                Based on your symptoms:
                🧪 Recommended Tests: Basic Health Checkup
                👨‍⚕ Doctor: General Physician

                Please provide patient name:
            """;
        }

        // ✅ STEP 2 — capture patient name ONLY when expected
        if (waitingForName && readyToBook) {
            session.removeAttribute("waitingForName");

            return "Thank you! In a full system, we would proceed to book an appointment here.";
        }

        return "Please describe your symptoms.";
    }
}