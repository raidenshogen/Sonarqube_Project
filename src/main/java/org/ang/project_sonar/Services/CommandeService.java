package org.ang.project_sonar.Services;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CommandeService {

        // ❌ Problem 1: SQL injection risk (if used with real DB)
        public String searchCommandes(String query) {
            // Intentional vulnerability: direct use of user input in query
            String sql = "SELECT * FROM commandes WHERE description LIKE '%" + query + "%'";
            return "Query: " + sql;
        }

        // ❌ Problem 2: Unused method
        public List<String> getAllCommandes() {
            List<String> commandes = new ArrayList<>();
            commandes.add("CMD001");
            commandes.add("CMD002");
            return commandes;
        }

        // ❌ Problem 3: Unused parameter
        public String getCommandeStatus(String commandeId) {
            // commandeId parameter is not used
            return "Status: default";
        }

        // ❌ Problem 4: Method with high complexity
        public String processCommande(String action, String data) {
            if (action != null) {
                if (action.equals("create")) {
                    if (data != null) {
                        if (data.length() > 10) {
                            if (data.contains("premium")) {
                                return "Premium commande created";
                            } else {
                                return "Commande created";
                            }
                        } else {
                            return "Data too short";
                        }
                    } else {
                        return "No data provided";
                    }
                } else if (action.equals("update")) {
                    if (data != null) {
                        return "Commande updated";
                    } else {
                        return "No data for update";
                    }
                } else if (action.equals("delete")) {
                    return "Commande deleted";
                } else {
                    return "Unknown action";
                }
            }
            return "No action specified";
        }

        public String createCommande(String userId) {
            return "Commande created for user: " + userId;
        }
    }

