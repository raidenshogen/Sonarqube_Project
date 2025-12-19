package org.ang.project_sonar.services;

import org.ang.project_sonar.dao.Commande;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;



@SpringBootTest
class CommandeServiceTest {

    @Test
    void testSearchCommandes() {
        CommandeService service = new CommandeService();
        String result = service.searchCommandes("test");
        assertNotNull(result);
        assertTrue(result.contains("Query:"));
    }

    @Test
    void testGetAllCommandes() {
        CommandeService service = new CommandeService();
        List<Commande> commandes = service.getAllCommandes();
        assertNotNull(commandes);
        assertEquals(2, commandes.size());
        assertEquals("CMD001", commandes.get(0).getCommandeNumber());
    }

    @Test
    void testGetCommandeStatus() {
        CommandeService service = new CommandeService();
        String status = service.getCommandeStatus("123");
        assertNotNull(status);
        assertEquals("Status: active", status);
    }

}