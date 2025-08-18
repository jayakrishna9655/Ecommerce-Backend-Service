package com.example.Ecommerce.C_Controller;

import com.example.Ecommerce.C_Entite.ContactEntite;
import com.example.Ecommerce.C_Repository.ContactRepository;
import com.example.Ecommerce.C_Service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")
public class ContactController {

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private EmailService emailService;

    // POST to: /api/contact
  
    @PostMapping
    public ResponseEntity<Map<String, String>> saveContact(@RequestBody ContactEntite contact) {
        Map<String, String> response = new HashMap<>();

        try {
            // Validate
            if (contact.getEmail() == null || contact.getEmail().isBlank()) {
                response.put("error", "Email is required.");
                return ResponseEntity.badRequest().body(response);
            }

            contactRepository.save(contact);

            // Email to Admin
            String adminSubject = "New Contact Message from " + contact.getName();
            String adminBody = "Name: " + contact.getName() + "\nEmail: " + contact.getEmail() + "\nMessage: " + contact.getMessage();
            emailService.sendContactEmail("jayakrishna96555@gmail.com", adminSubject, adminBody);

            // Auto-reply to User
            String userSubject = "Thanks for contacting us!";
            String userBody = "Hi " + contact.getName() + ",\n\nThanks for reaching out...";
            emailService.sendContactEmail(contact.getEmail(), userSubject, userBody);

            response.put("message", "Message received and emails sent!");
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            e.printStackTrace(); // log actual error in console
            response.put("error", "Something went wrong: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }




}
