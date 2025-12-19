package org.ang.project_sonar.dao;



import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class CommandeTest {

    @Test
    void testCustomConstructor() {
        LocalDateTime now = LocalDateTime.now();
        Commande commande = new Commande("CMD001", "Première commande", now, BigDecimal.valueOf(150.0));

        assertEquals("CMD001", commande.getCommandeNumber());
        assertEquals("Première commande", commande.getDescription());
        assertEquals(now, commande.getCreationDate());
        assertEquals(BigDecimal.valueOf(150.0), commande.getTotalAmount());
        assertNull(commande.getClient()); // pas défini dans le constructeur
    }

    @Test
    void testIdGetterSetter() {
        Commande commande = new Commande();
        commande.setId(1L);
        assertEquals(1L, commande.getId());
    }

    @Test
    void testCommandeNumberGetterSetter() {
        Commande commande = new Commande();
        commande.setCommandeNumber("CMD999");
        assertEquals("CMD999", commande.getCommandeNumber());
    }

    @Test
    void testDescriptionGetterSetter() {
        Commande commande = new Commande();
        commande.setDescription("Commande d'urgence");
        assertEquals("Commande d'urgence", commande.getDescription());
    }

    @Test
    void testCreationDateGetterSetter() {
        LocalDateTime date = LocalDateTime.of(2025, 12, 20, 10, 30);
        Commande commande = new Commande();
        commande.setCreationDate(date);
        assertEquals(date, commande.getCreationDate());
    }

    @Test
    void testTotalAmountGetterSetter() {
        Commande commande = new Commande();
        commande.setTotalAmount(BigDecimal.valueOf(299.99));
        assertEquals(BigDecimal.valueOf(299.99), commande.getTotalAmount());
    }

    @Test
    void testClientGetterSetter() {
        Commande commande = new Commande();
        User user = new User();
        user.setId(100L);
        user.setName("Zineb");
        user.setEmail("zineb@example.com");

        commande.setClient(user);
        assertEquals(user, commande.getClient());
        assertEquals("Zineb", commande.getClient().getName());
    }
}