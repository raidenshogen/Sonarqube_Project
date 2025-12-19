package org.ang.project_sonar.controller;

import org.ang.project_sonar.services.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class UserControllerTest {



        @Mock
        private UserService userService;

        @InjectMocks
        private UserController controller;

        @BeforeEach
        void setUp() {
            MockitoAnnotations.openMocks(this);
        }

        @Test
        void searchUsers_validQuery_returnsOk() {
            when(userService.searchUsers("john")).thenReturn("Search results for: john");
            var response = controller.searchUsers("john");
            assertEquals(200, response.getStatusCode().value());
            assertEquals("Search results for: john", response.getBody());
        }

        @Test
        void searchUsers_emptyQuery_returnsBadRequest() {
            var response = controller.searchUsers("");
            assertEquals(400, response.getStatusCode().value());
            assertEquals("Query cannot be empty", response.getBody());
        }

        @Test
        void searchUsers_nullQuery_returnsBadRequest() {
            var response = controller.searchUsers(null);
            assertEquals(400, response.getStatusCode().value());
            assertEquals("Query cannot be empty", response.getBody());
        }

        @Test
        void login_validAdminCredentials_returnsSuccess() {
            var response = controller.login("admin", "password123");
            assertEquals(200, response.getStatusCode().value());
            assertEquals("Login successful", response.getBody());
        }

        @Test
        void login_invalidPassword_returnsUnauthorized() {
            var response = controller.login("admin", "wrong");
            assertEquals(401, response.getStatusCode().value());
            assertEquals("Login failed", response.getBody());
        }

        @Test
        void login_nonAdminUser_returnsUnauthorized() {
            var response = controller.login("user", "password123");
            assertEquals(401, response.getStatusCode().value());
            assertEquals("Login failed", response.getBody());
        }

        @Test
        void login_missingUsername_returnsBadRequest() {
            var response = controller.login("", "password123");
            assertEquals(400, response.getStatusCode().value());
            assertEquals("Username and password are required", response.getBody());
        }

        @Test
        void login_missingPassword_returnsBadRequest() {
            var response = controller.login("admin", "");
            assertEquals(400, response.getStatusCode().value());
            assertEquals("Username and password are required", response.getBody());
        }

        @Test
        void getUserProfile_validUserId_returnsProfile() {
            when(userService.getUserProfile("U123")).thenReturn("Profile for user: U123");
            var response = controller.getUserProfile("U123");
            assertEquals(200, response.getStatusCode().value());
            assertEquals("Profile for user: U123", response.getBody());
        }

        @Test
        void getUserProfile_emptyUserId_returnsBadRequest() {
            var response = controller.getUserProfile("");
            assertEquals(400, response.getStatusCode().value());
            assertEquals("User ID cannot be empty", response.getBody());
        }

        @Test
        void getUserStatus_active_returnsActiveMessage() {
            var response = controller.getUserStatus("active");
            assertEquals(200, response.getStatusCode().value());
            assertEquals("Active user", response.getBody());
        }

        @Test
        void getUserStatus_unknown_returnsUnknown() {
            var response = controller.getUserStatus("unknown");
            assertEquals(200, response.getStatusCode().value());
            assertEquals("Unknown status", response.getBody());
        }

        @Test
        void getUserStatus_null_returnsBadRequest() {
            var response = controller.getUserStatus(null);
            assertEquals(400, response.getStatusCode().value());
            assertEquals("Status cannot be null", response.getBody());
        }
    }
