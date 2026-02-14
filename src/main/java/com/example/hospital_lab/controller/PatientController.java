package com.example.hospital_lab.controller;

import com.example.hospital_lab.model.Patient;
import com.example.hospital_lab.model.LabTest;
import com.example.hospital_lab.repository.PatientRepository;
import com.example.hospital_lab.repository.LabTestRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin("*")
public class PatientController {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private LabTestRepository labTestRepository;

    // ---------------------------------------------------------
    // GET ALL PATIENTS
    // ---------------------------------------------------------
    @GetMapping
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // ---------------------------------------------------------
    // ADD PATIENT
    // ---------------------------------------------------------
    @PostMapping
    public String addPatient(@RequestBody Patient patient) {

        if (patient.getLabTest() != null && patient.getLabTest().getId() != null) {
            LabTest test = labTestRepository.findById(patient.getLabTest().getId())
                    .orElseThrow(() -> new RuntimeException("Lab Test not found"));
            patient.setLabTest(test);
        }

        patientRepository.save(patient);
        return "Patient added successfully";
    }

    // ---------------------------------------------------------
    // PDF: SINGLE PATIENT
    // ---------------------------------------------------------
    @GetMapping("/{id}/pdf")
    public ResponseEntity<byte[]> generatePatientPdf(@PathVariable Long id) {

        Optional<Patient> opt = patientRepository.findById(id);
        if (opt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Patient patient = opt.get();

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Document document = new Document();
            PdfWriter.getInstance(document, out);
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14);
            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 12);

            document.add(new Paragraph("🏥 Hospital Lab Management System", titleFont));
            document.add(new Paragraph("Patient Report", headerFont));
            document.add(new Paragraph("Generated on: " + LocalDate.now(), normalFont));
            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100);

            table.addCell("Patient ID");
            table.addCell(String.valueOf(patient.getId()));

            table.addCell("Name");
            table.addCell(patient.getName());

            table.addCell("Age");
            table.addCell(String.valueOf(patient.getAge()));

            table.addCell("Gender");
            table.addCell(patient.getGender());

            table.addCell("Contact");
            table.addCell(patient.getContact());

            if (patient.getLabTest() != null) {
                table.addCell("Lab Test");
                table.addCell(patient.getLabTest().getTestName());
            }

            document.add(table);
            document.close();

            return ResponseEntity
                    .ok()
                    .header("Content-Disposition", "attachment; filename=patient_" + patient.getId() + ".pdf")
                    .contentType(org.springframework.http.MediaType.APPLICATION_PDF)
                    .body(out.toByteArray());

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // ---------------------------------------------------------
    // PDF: ALL PATIENTS
    // ---------------------------------------------------------
    @GetMapping("/pdf/all")
    public ResponseEntity<byte[]> generateAllPatientsPdf() {

        List<Patient> patients = patientRepository.findAll();

        if (patients.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Document document = new Document();
            PdfWriter.getInstance(document, out);
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 11);

            document.add(new Paragraph("🏥 Hospital Lab Management System", titleFont));
            document.add(new Paragraph("All Patients Report", headerFont));
            document.add(new Paragraph("Generated on: " + LocalDate.now(), normalFont));
            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(5);
            table.setWidthPercentage(100);

            table.addCell("ID");
            table.addCell("Name");
            table.addCell("Age");
            table.addCell("Gender");
            table.addCell("Contact");

            for (Patient p : patients) {
                table.addCell(String.valueOf(p.getId()));
                table.addCell(p.getName());
                table.addCell(String.valueOf(p.getAge()));
                table.addCell(p.getGender());
                table.addCell(p.getContact());
            }

            document.add(table);
            document.close();

            return ResponseEntity
                    .ok()
                    .header("Content-Disposition", "attachment; filename=all_patients_report.pdf")
                    .contentType(org.springframework.http.MediaType.APPLICATION_PDF)
                    .body(out.toByteArray());

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // ---------------------------------------------------------
    // UPDATE PATIENT
    // ---------------------------------------------------------
    @PutMapping("/{id}")
    public String updatePatient(@PathVariable Long id, @RequestBody Patient updatedPatient) {

        return patientRepository.findById(id)
                .map(patient -> {

                    patient.setName(updatedPatient.getName());
                    patient.setAge(updatedPatient.getAge());
                    patient.setGender(updatedPatient.getGender());
                    patient.setContact(updatedPatient.getContact());

                    if (updatedPatient.getLabTest() != null && updatedPatient.getLabTest().getId() != null) {
                        LabTest test = labTestRepository.findById(updatedPatient.getLabTest().getId())
                                .orElseThrow(() -> new RuntimeException("Lab Test not found"));
                        patient.setLabTest(test);
                    }

                    patientRepository.save(patient);
                    return "Patient updated successfully";
                })
                .orElse("Patient not found");
    }

    // ---------------------------------------------------------
    // DELETE PATIENT
    // ---------------------------------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePatient(@PathVariable Long id) {

        if (!patientRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        patientRepository.deleteById(id);
        return ResponseEntity.ok("Patient deleted successfully");
    }
}