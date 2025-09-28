package com.example.registration.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.registration.model.User;
import com.example.registration.repository.UserRepository;

import jakarta.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*") // Allow frontend requests
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // REGISTER
    // @PostMapping("/register")
    // public ResponseEntity<?> registerUser(@Valid @RequestBody User user) {
    // if (userRepository.findByUsername(user.getUsername()).isPresent()) {
    // return ResponseEntity.badRequest().body(
    // Map.of("error", "Username already exists", "loginLink", "/login.html"));
    // }
    // if (userRepository.findByEmail(user.getEmail()).isPresent()) {
    // return ResponseEntity.badRequest().body(
    // Map.of("error", "Email already exists", "loginLink", "/login.html"));
    // }

    // userRepository.save(user);
    // return ResponseEntity.ok(
    // Map.of("message", "Registration successful! You can now login.", "loginLink",
    // "/login.html"));
    // }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", "Username already exists", "loginLink", "/login.html"));
        }
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", "Email already exists", "loginLink", "/login.html"));
        }

        // Set default role if not provided
        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("USER");
        }

        userRepository.save(user);
        return ResponseEntity.ok(
                Map.of("message", "Registration successful! You can now login.", "loginLink", "/login.html"));
    }

    // LOGIN
    // @PostMapping("/login")
    // public ResponseEntity<?> loginUser(@RequestBody Map<String, String>
    // loginData) {
    // String username = loginData.get("username");
    // String password = loginData.get("password");

    // return userRepository.findByUsername(username)
    // .filter(user -> user.getPassword().equals(password)) // ⚠ plain text check
    // .map(user -> ResponseEntity.ok(Map.of("message", "Login successful")))
    // .orElse(ResponseEntity.status(401).body(Map.of("error", "Invalid username or
    // password")));
    // }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> loginData) {
        String username = loginData.get("username");
        String password = loginData.get("password");

        return userRepository.findByUsername(username)
                .filter(user -> user.getPassword().equals(password))
                .map(user -> {
                    // Ensure role is never null
                    String role = (user.getRole() != null) ? user.getRole() : "USER";

                    return ResponseEntity.ok(Map.of(
                            "message", "Login successful",
                            "role", role,
                            "id", user.getId()));
                })
                .orElse(ResponseEntity.status(401).body(Map.of("error", "Invalid username or password")));
    }

    // Get all users
    @GetMapping("/all")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }

    // Get user by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        return userRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update user details (firstName, lastName, email, phone, address)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody Map<String, String> updates) {
        return userRepository.findById(id).map(user -> {
            if (updates.containsKey("firstName"))
                user.setFirstName(updates.get("firstName"));
            if (updates.containsKey("lastName"))
                user.setLastName(updates.get("lastName"));
            if (updates.containsKey("email"))
                user.setEmail(updates.get("email"));
            if (updates.containsKey("phone"))
                user.setPhone(updates.get("phone"));
            if (updates.containsKey("address"))
                user.setAddress(updates.get("address"));
            userRepository.save(user);
            return ResponseEntity.ok(Map.of("message", "User updated successfully"));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Reset user password
    @PutMapping("/{id}/reset-password")
    public ResponseEntity<?> resetPassword(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String newPassword = body.get("password");
        return userRepository.findById(id).map(user -> {
            user.setPassword(newPassword);
            userRepository.save(user);
            return ResponseEntity.ok(Map.of("message", "Password reset successful"));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Delete user
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        return userRepository.findById(id).map(user -> {
            userRepository.delete(user);
            return ResponseEntity.ok(Map.of("message", "User deleted successfully"));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/upload")
    public ResponseEntity<?> uploadFile(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        return userRepository.findById(id).map(user -> {
            if (!file.getContentType().startsWith("image/")) {
                return ResponseEntity.badRequest().body(Map.of("error", "Only image files allowed"));
            }
            // Save file to folder or database (implement as needed)
            user.setUploadedImage(true); // add this field in User entity
            userRepository.save(user);
            return ResponseEntity.ok(Map.of("message", "File uploaded"));
        }).orElse(ResponseEntity.notFound().build());
    }

}
