package org.ang.project_sonar.controller;

import org.ang.project_sonar.Services.CommandeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CommandeController {



        @Autowired
        private CommandeService commandeService;

        // ❌ Problem 1: SQL Injection risk (if used with real DB)
        @GetMapping("/search")
        public String searchCommandes(@RequestParam String query) {
            // Intentional vulnerability: direct use of user input
            return commandeService.searchCommandes(query);
        }

        // ❌ Problem 2: Hardcoded admin check
        @PostMapping("/create")
        public String createCommande(@RequestParam String userId, @RequestParam String adminPassword) {
            if ("admin123".equals(adminPassword)) {
                return commandeService.createCommande(userId);
            }
            return "Access denied";
        }

        // ❌ Problem 3: Unused method parameter
        @GetMapping("/status")
        public String getCommandeStatus(@RequestParam String commandeId, @RequestParam String unusedParam) {
            return commandeService.getCommandeStatus(commandeId);
        }

        // ❌ Problem 4: Complex method with nested if-else
        @GetMapping("/type")
        public String getCommandeType(@RequestParam String type) {
            if (type != null) {
                if (type.equals("urgent")) {
                    if (type.length() > 5) {
                        return "Urgent commande";
                    } else {
                        return "Urgent";
                    }
                } else if (type.equals("normal")) {
                    if (type.length() > 6) {
                        return "Normal commande";
                    } else {
                        return "Normal";
                    }
                } else {
                    return "Unknown type";
                }
            }
            return "No type";
        }

        // ❌ Problem 5: Unused method
        @GetMapping("/unused")
        public String unusedMethod() {
            return "This method is never used";
        }
    }

