package org.ang.project_sonar.Services;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
        public String searchUsers(String query) {
            if (query == null || query.trim().isEmpty()) {
                return "Query cannot be empty";
            }
            String sanitizedQuery = query.replaceAll("[^a-zA-Z0-9\\s]", "");
            return "Search results for: " + sanitizedQuery;
        }

        public String getUserProfile(String userId) {
            if (userId == null || userId.trim().isEmpty()) {
                return "User ID cannot be empty";
            }
            return "Profile for user: " + userId;
        }
    }
