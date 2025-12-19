package org.ang.project_sonar.controller;

import org.ang.project_sonar.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
        @Autowired
        private UserService userService;

        // ❌ Problem 1: SQL Injection risk (if used with real DB)
        @GetMapping("/search")
        public String searchUsers(@RequestParam String query) {
            // Intentional vulnerability: direct use of user input
            return userService.searchUsers(query);
        }

        // ❌ Problem 2: Hardcoded password
        @PostMapping("/login")
        public String login(@RequestParam String username, @RequestParam String password) {
            if ("admin".equals(username) && "password123".equals(password)) {
                return "Login successful";
            }
            return "Login failed";
        }

        // ❌ Problem 3: Unused method parameter
        @GetMapping("/profile")
        public String getUserProfile(@RequestParam String userId, @RequestParam String unusedParam) {
            return userService.getUserProfile(userId);
        }

        // ❌ Problem 4: Complex method with nested if-else
        @GetMapping("/status")
        public String getUserStatus(@RequestParam String status) {
            if (status != null) {
                if (status.equals("active")) {
                    if (status.length() > 5) {
                        return "Active user";
                    } else {
                        return "Active";
                    }
                } else if (status.equals("inactive")) {
                    if (status.length() > 8) {
                        return "Inactive user";
                    } else {
                        return "Inactive";
                    }
                } else {
                    return "Unknown status";
                }
            }
            return "No status";
        }

        // ❌ Problem 5: Unused method
        @GetMapping("/unused")
        public String unusedMethod() {
            return "This method is never used";
        }
    }

