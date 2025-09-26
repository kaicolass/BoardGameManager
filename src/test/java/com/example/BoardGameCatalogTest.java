package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Optional;
import com.example.BoardGame;
import com.example.BoardGameCatalog;

public class BoardGameCatalogTest {

    private BoardGameCatalog catalog;

    @BeforeEach
    void setUp() {
        catalog = new BoardGameCatalog();
    }

    @Test
    void testAddGameAndGetTotal() {
        BoardGame catan = new BoardGame("Catan", 3, 4, "Asmodee (Galápagos)");
        catalog.addGame(catan);
        assertEquals(1, catalog.getTotalGames());
    }

    @Test
    void testFindGameByName() {
        BoardGame azul = new BoardGame("Azul", 2, 4, "Asmodee (Galápagos)");
        catalog.addGame(azul);
        assertTrue(catalog.findGameByName("Azul").isPresent());
        assertFalse(catalog.findGameByName("Ticket to Ride").isPresent());
    }
}