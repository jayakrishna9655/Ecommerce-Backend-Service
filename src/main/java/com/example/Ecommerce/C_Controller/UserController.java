package com.example.Ecommerce.C_Controller;

import com.example.Ecommerce.C_Entite.User;
import java.util.HashMap;
import java.util.Map;
import com.example.Ecommerce.C_Repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@Valid @RequestBody User user, BindingResult result) {
        if (result.hasErrors()) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Invalid input: " + result.getFieldError().getDefaultMessage());
            return ResponseEntity.badRequest().body(error);
        }

        if (userRepository.findByEmail(user.getEmail()) != null) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "User already exists with email: " + user.getEmail());
            return ResponseEntity.status(409).body(error);
        }

        return ResponseEntity.ok(userRepository.save(user));
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        User foundUser = userRepository.findByEmailAndPassword(user.getEmail(), user.getPassword());

        if (foundUser == null) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Invalid email or password");
            return ResponseEntity.status(401).body(error);
        }

        Map<String, String> success = new HashMap<>();
        success.put("message", "Login successful: " + foundUser.getUserName());
        return ResponseEntity.ok(success);
    }

}
