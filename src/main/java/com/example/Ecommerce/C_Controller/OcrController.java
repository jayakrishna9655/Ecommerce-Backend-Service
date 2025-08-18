package com.example.Ecommerce.C_Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/ocr")
@CrossOrigin(origins = "*") // Allow Angular to connect
public class OcrController {

    @PostMapping
    public ResponseEntity<?> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            // Save uploaded file to a temp location
            Path tempFile = Files.createTempFile("ocr_upload_", "_" + file.getOriginalFilename());
            Files.copy(file.getInputStream(), tempFile, StandardCopyOption.REPLACE_EXISTING);

            // Command to run your Python OCR script
            String pythonPath = "C:\\Users\\jayak\\AppData\\Local\\Programs\\Python\\Python313\\python.exe"; // Or "python3" depending on your system
            String scriptPath = "C:\\Credo System\\Angular_projects\\OCR\\ocrCode.py";

            ProcessBuilder pb = new ProcessBuilder(
                    pythonPath,
                    scriptPath,
                    tempFile.toString()
            );

            pb.redirectErrorStream(true);
            Process process = pb.start();

            // Read Python output
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            StringBuilder output = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }

            int exitCode = process.waitFor();
            if (exitCode != 0) {
                return ResponseEntity.status(500).body("OCR script failed");
            }

            // Return OCR result as JSON
            Map<String, String> result = new HashMap<>();
            result.put("text", output.toString().trim());
            return ResponseEntity.ok(result);


        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
}
