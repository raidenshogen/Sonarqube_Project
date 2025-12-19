package org.ang.project_sonar.services;

import org.ang.project_sonar.dao.Commande;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
/**
 * Service class for managing commandes.
 */
@Service
public class CommandeService {
    /**
     * Service class for managing commandes.
     */
    @Value("${app.admin.password}")
    private String adminPassword;

    public boolean validateAdmin(String username, String password) {
        return "admin".equals(username) && adminPassword != null && adminPassword.equals(password);
    }
    public String searchCommandes(String query) {
        if (query == null || query.trim().isEmpty()) {
            return "Query cannot be empty";
        }
        // Simulate prepared statement
        String sanitizedQuery = query.replaceAll("[^a-zA-Z0-9\\s]", "");
        String sql = "SELECT * FROM commandes WHERE description LIKE ?";
        return "Query: " + sql + " with parameter: " + sanitizedQuery;
    }
    /**
     * Gets all commandes.
     * @return A list of all commandes
     */

        public List<Commande> getAllCommandes() {
            List<Commande> commandes = new ArrayList<>();
            commandes.add(new Commande("CMD001", "First order",LocalDateTime.now(), java.math.BigDecimal.valueOf(100)));
            commandes.add(new Commande("CMD002", "Second order", LocalDateTime.now(), java.math.BigDecimal.valueOf(200)));
            return commandes;
        }

        public String getCommandeStatus(String commandeId) {
            if (commandeId == null || commandeId.trim().isEmpty()) {
                return "Commande ID cannot be empty";
            }
            return "Status: active";
        }

    public String processCommande(String action, String data) {
        if (action == null) {
            return "No action specified";
        }
        switch (action.toLowerCase()) {
            case "create":
                if (data != null && data.length() > 10) {
                    if (data.contains("premium")) {
                        return "Premium commande created";
                    } else {
                        return "Commande created";
                    }
                } else {
                    return "Data too short";
                }
            case "update":
                if (data != null) {
                    return "Commande updated";
                } else {
                    return "No data for update";
                }
            case "delete":
                return "Commande deleted";
            default:
                return "Unknown action";
        }

        }

        public String createCommande(String userId) {
            if (userId == null || userId.trim().isEmpty()) {
                return "User ID cannot be empty";
            }
            return "Commande created for user: " + userId;
        }
    }


