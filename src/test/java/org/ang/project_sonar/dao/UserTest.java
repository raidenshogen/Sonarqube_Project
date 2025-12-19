
package org.ang.project_sonar.dao;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

    class UserTest {

        @Test
        void testIdGetterSetter() {
            User user = new User();
            user.setId(1L);
            assertEquals(1L, user.getId());
        }

        @Test
        void testNameGetterSetter() {
            User user = new User();
            user.setName("John Doe");
            assertEquals("John Doe", user.getName());
        }

        @Test
        void testEmailGetterSetter() {
            User user = new User();
            user.setEmail("john@example.com");
            assertEquals("john@example.com", user.getEmail());
        }
    }
