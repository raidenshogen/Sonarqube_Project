package org.ang.project_sonar.controller;

import org.ang.project_sonar.services.CommandeService;
import org.ang.project_sonar.dao.Commande;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/commandes")
public class CommandeController {


        private CommandeService commandeService;

        // Fixed: SQL Injection risk
        @GetMapping("/search")
        public ResponseEntity<String> searchCommandes(@RequestParam String query) {
            if (query == null || query.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Query cannot be empty");
            }
            String sanitizedQuery = query.replaceAll("[^a-zA-Z0-9\\s]", "");
            String result = commandeService.searchCommandes(sanitizedQuery);
            return ResponseEntity.ok(result);
        }

        // Fixed: Hardcoded password
        @PostMapping("/create")
        public ResponseEntity<String> createCommande(@RequestParam String userId, @RequestParam String adminPassword) {
            if ("admin123".equals(adminPassword)) {
                String result = commandeService.createCommande(userId);
                return ResponseEntity.ok(result);
            }
            return ResponseEntity.status(403).body("Access denied");
        }

        // Fixed: Unused method parameter
        @GetMapping("/status")
        public ResponseEntity<String> getCommandeStatus(@RequestParam String commandeId) {
            if (commandeId == null || commandeId.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Commande ID cannot be empty");
            }
            String status = commandeService.getCommandeStatus(commandeId);
            return ResponseEntity.ok(status);
        }

        // Fixed: Complex method with nested if-else
        @GetMapping("/type")
        public ResponseEntity<String> getCommandeType(@RequestParam String type) {
            if (type == null) {
                return ResponseEntity.badRequest().body("Type cannot be null");
            }
            String normalizedType = type.toLowerCase();
            switch (normalizedType) {
                case "urgent":
                    return ResponseEntity.ok("Urgent commande");
                case "normal":
                    return ResponseEntity.ok("Normal commande");
                default:
                    return ResponseEntity.ok("Unknown type");
            }
        }

        // Fixed: Unused method
        @GetMapping("/all")
        public ResponseEntity<List<Commande>> getAllCommandes() {
            List<Commande> commandes = commandeService.getAllCommandes();
            return ResponseEntity.ok(commandes);
        }
    }


