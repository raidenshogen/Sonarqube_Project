package org.ang.project_sonar.controller;

import org.ang.project_sonar.services.CommandeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CommandeControllerTest {

    @Mock
    private CommandeService commandeService;

    @InjectMocks
    private CommandeController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void searchCommandes_validQuery_returnsOk() {
        when(commandeService.searchCommandes("laptop"))
                .thenReturn("Query: SELECT * FROM commandes WHERE description LIKE ? with parameter: laptop");

        var response = controller.searchCommandes("laptop");
        assertEquals(200, response.getStatusCode().value());
        assertEquals("Query: SELECT * FROM commandes WHERE description LIKE ? with parameter: laptop", response.getBody());
    }

    @Test
    void searchCommandes_emptyQuery_returnsBadRequest() {
        var response = controller.searchCommandes("");
        assertEquals(400, response.getStatusCode().value());
        assertEquals("Query cannot be empty", response.getBody());
    }

    @Test
    void createCommande_validUserId_returnsOk() {
        when(commandeService.createCommande("U123"))
                .thenReturn("Commande created for user: U123");

        var response = controller.createCommande("U123");
        assertEquals(200, response.getStatusCode().value());
        assertEquals("Commande created for user: U123", response.getBody());
    }

    @Test
    void createCommande_emptyUserId_returnsBadRequest() {
        var response = controller.createCommande("");
        assertEquals(400, response.getStatusCode().value());
        assertEquals("User ID cannot be empty", response.getBody());
    }

    @Test
    void getCommandeStatus_validId_returnsOk() {
        when(commandeService.getCommandeStatus("CMD1"))
                .thenReturn("Status: active");

        var response = controller.getCommandeStatus("CMD1");
        assertEquals(200, response.getStatusCode().value());
        assertEquals("Status: active", response.getBody());
    }

    @Test
    void getCommandeType_urgent_returnsUrgentMessage() {
        var response = controller.getCommandeType("urgent");
        assertEquals(200, response.getStatusCode().value());
        assertEquals("Urgent commande", response.getBody());
    }

    @Test
    void getAllCommandes_returnsList() {
        // Assuming getAllCommandes returns non-null list
        var response = controller.getAllCommandes();
        assertEquals(200, response.getStatusCode().value());
        assertNotNull(response.getBody());
    }
}