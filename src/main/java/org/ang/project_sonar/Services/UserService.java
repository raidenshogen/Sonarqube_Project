package org.ang.project_sonar.Services;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

        // ❌ Problem 1: SQL injection risk (if used with real DB)
        public String searchUsers(String query) {
            // Intentional vulnerability: direct use of user input in query
            String sql = "SELECT * FROM users WHERE name LIKE '%" + query + "%'";
            return "Query: " + sql;
        }

        // ❌ Problem 2: Unused method
        public List<String> getAllUsers() {
            List<String> users = new ArrayList<>();
            users.add("John");
            users.add("Jane");
            return users;
        }

        // ❌ Problem 3: Unused parameter
        public String getUserProfile(String userId) {
            // userId parameter is not used
            return "Profile for user: default";
        }

        // ❌ Problem 4: Method with high complexity
        public String processUser(String action, String data) {
            if (action != null) {
                if (action.equals("create")) {
                    if (data != null) {
                        if (data.length() > 10) {
                            if (data.contains("admin")) {
                                return "Admin user created";
                            } else {
                                return "User created";
                            }
                        } else {
                            return "Data too short";
                        }
                    } else {
                        return "No data provided";
                    }
                } else if (action.equals("update")) {
                    if (data != null) {
                        return "User updated";
                    } else {
                        return "No data for update";
                    }
                } else if (action.equals("delete")) {
                    return "User deleted";
                } else {
                    return "Unknown action";
                }
            }
            return "No action specified";
        }
    }