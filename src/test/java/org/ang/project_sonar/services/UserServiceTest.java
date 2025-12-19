package org.ang.project_sonar.services;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserServiceTest {
        @Test
        void testSearchUsers() {
            UserService service = new UserService();
            String result = service.searchUsers("test");
            assertNotNull(result);
            assertTrue(result.contains("Search results for:"));
        }

        @Test
        void testGetUserProfile() {
            UserService service = new UserService();
            String profile = service.getUserProfile("123");
            assertNotNull(profile);
            assertEquals("Profile for user: 123", profile);
        }
    }
