package org.ang.project_sonar.services;

import org.ang.project_sonar.dao.Commande;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.util.ReflectionTestUtils;


@SpringBootTest
class CommandeServiceTest {

    private CommandeService service;

    @BeforeEach
    void setUp() {
        service = new CommandeService();
        // Inject fake admin password for testing
        ReflectionTestUtils.setField(service, "adminPassword", "secret123");
    }

    @Test
    void validateAdmin_validCredentials_returnsTrue() {
        assertTrue(service.validateAdmin("admin", "secret123"));
    }

    @Test
    void validateAdmin_invalidPassword_returnsFalse() {
        assertFalse(service.validateAdmin("admin", "wrong"));
    }

    @Test
    void validateAdmin_nonAdminUser_returnsFalse() {
        assertFalse(service.validateAdmin("user", "secret123"));
    }

    @Test
    void searchCommandes_emptyQuery_returnsErrorMessage() {
        assertEquals("Query cannot be empty", service.searchCommandes(""));
    }

    @Test
    void searchCommandes_validQuery_returnsSanitizedSql() {
        String result = service.searchCommandes("test123!");
        assertTrue(result.contains("test123"));
        assertFalse(result.contains("!"));
    }

    @Test
    void getAllCommandes_returnsNonEmptyList() {
        assertFalse(service.getAllCommandes().isEmpty());
        assertEquals(2, service.getAllCommandes().size());
    }

    @Test
    void getCommandeStatus_nullId_returnsError() {
        assertEquals("Commande ID cannot be empty", service.getCommandeStatus(null));
    }

    @Test
    void getCommandeStatus_validId_returnsStatus() {
        assertEquals("Status: active", service.getCommandeStatus("123"));
    }

    @Test
    void createCommande_emptyUserId_returnsError() {
        assertEquals("User ID cannot be empty", service.createCommande(""));
    }

    @Test
    void createCommande_validUserId_returnsSuccess() {
        assertTrue(service.createCommande("U1").contains("U1"));
    }

    @Test
    void processCommande_createWithPremium_returnsPremiumMessage() {
        assertEquals("Premium commande created", service.processCommande("create", "premium order"));
    }

    @Test
    void processCommande_unknownAction_returnsUnknown() {
        assertEquals("Unknown action", service.processCommande("cancel", null));
    }


}