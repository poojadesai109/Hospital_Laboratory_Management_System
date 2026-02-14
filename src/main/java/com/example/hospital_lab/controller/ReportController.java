package com.example.hospital_lab.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import java.io.ByteArrayOutputStream;

@RestController
@RequestMapping("/api/report")
@CrossOrigin(origins = "*")
public class ReportController {

    @GetMapping("/generate")
    public ResponseEntity<byte[]> generatePdfReport() {
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            Document document = new Document();
            PdfWriter.getInstance(document, out);

            document.open();
            document.add(new Paragraph("CITY CARE HOSPITAL", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 22)));
            document.add(new Paragraph("Hospital Summary Report\n\n"));
            document.add(new Paragraph("Generated On: " + java.time.LocalDate.now()));
            document.add(new Paragraph("\n-------------------------------------\n"));
            document.add(new Paragraph("This is a sample auto-generated hospital report."));
            document.add(new Paragraph("\nYou can add Patients, Tests, Samples, Revenue, etc.\n"));
            document.add(new Paragraph("\n-------------------------------------\n"));
            document.add(new Paragraph("End of Report"));

            document.close();

            byte[] pdfBytes = out.toByteArray();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "hospital_report.pdf");

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
