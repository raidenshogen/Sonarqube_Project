package org.ang.project_sonar.services;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserServiceTest {
    private final UserService service = new UserService();

    @Test
    void searchUsers_emptyQuery_returnsError() {
        assertEquals("Query cannot be empty", service.searchUsers(""));
    }

    @Test
    void searchUsers_validQuery_returnsResult() {
        String result = service.searchUsers("john");
        assertTrue(result.contains("john"));
    }

    @Test
    void getUserProfile_emptyId_returnsError() {
        assertEquals("User ID cannot be empty", service.getUserProfile(""));
    }

    @Test
    void getUserProfile_validId_returnsProfile() {
        assertTrue(service.getUserProfile("123").contains("123"));
    }
    }
