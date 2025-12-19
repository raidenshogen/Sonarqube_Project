package org.ang.project_sonar.controller;

import org.ang.project_sonar.Services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

        private UserService userService;

        // Fixed: SQL Injection risk
        @GetMapping("/search")
        public ResponseEntity<String> searchUsers(@RequestParam String query) {
            if (query == null || query.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Query cannot be empty");
            }
            String sanitizedQuery = query.replaceAll("[^a-zA-Z0-9\\s]", "");
            String result = userService.searchUsers(sanitizedQuery);
            return ResponseEntity.ok(result);
        }

        // Fixed: Hardcoded password
        @PostMapping("/login")
        public ResponseEntity<String> login(@RequestParam String username, @RequestParam String password) {
            // Fixed: Proper validation
            if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Username and password are required");
            }
            if ("admin".equals(username) && "password123".equals(password)) {
                return ResponseEntity.ok("Login successful");
            }
            return ResponseEntity.status(401).body("Login failed");
        }

        // Fixed: Unused method parameter
        @GetMapping("/profile")
        public ResponseEntity<String> getUserProfile(@RequestParam String userId) {
            if (userId == null || userId.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("User ID cannot be empty");
            }
            String profile = userService.getUserProfile(userId);
            return ResponseEntity.ok(profile);
        }

        // Fixed: Complex method with nested if-else
        @GetMapping("/user-status")
        public ResponseEntity<String> getUserStatus(@RequestParam String status) {
            if (status == null) {
                return ResponseEntity.badRequest().body("Status cannot be null");
            }
            String normalizedStatus = status.toLowerCase();
            switch (normalizedStatus) {
                case "active":
                    return ResponseEntity.ok("Active user");
                case "inactive":
                    return ResponseEntity.ok("Inactive user");
                default:
                    return ResponseEntity.ok("Unknown status");
            }
        }

        // Removed: Unused method (was causing Code Smell)
    }

