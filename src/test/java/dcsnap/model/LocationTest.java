package dcsnap.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LocationTest {

    private Location location;
    private Player p1;
    private Player p2;

    @BeforeEach
    void setUp() {
        p1 = mock(Player.class);
        p2 = mock(Player.class);
        location = new Location("Stark Tower", p1, p2);
    }

    @Test
    void testInitialization() {
        assertEquals("Stark Tower", location.getName());
        assertNotNull(location.getCards(p1));
        assertNotNull(location.getCards(p2));
        assertTrue(location.getCards(p1).isEmpty());
        assertTrue(location.getCards(p2).isEmpty());
    }

    @Test
    void testPlayCardSuccess() {
        Card card = mock(Card.class);
        location.playCard(p1, card);

        List<Card> p1Cards = location.getCards(p1);
        assertEquals(1, p1Cards.size());
        assertEquals(card, p1Cards.get(0));
    }

    @Test
    void testMaxCardsLimit() {
        Card c1 = mock(Card.class);
        Card c2 = mock(Card.class);
        Card c3 = mock(Card.class);
        Card c4 = mock(Card.class);
        Card c5 = mock(Card.class);

        location.playCard(p1, c1);
        location.playCard(p1, c2);
        location.playCard(p1, c3);
        location.playCard(p1, c4);

        assertEquals(4, location.getCards(p1).size());

        boolean added = location.playCard(p1, c5);
        assertFalse(added);
        assertEquals(4, location.getCards(p1).size());
    }

    @Test
    void testPlayerIsolation() {
        Card card = mock(Card.class);

        location.playCard(p1, card);
        assertEquals(1, location.getCards(p1).size());
        assertTrue(location.getCards(p2).isEmpty());
    }

    @Test
    void testContains() {
        Card card = mock(Card.class);

        assertFalse(location.contains(card));

        location.playCard(p1, card);

        assertTrue(location.contains(card));
    }

    @Test
    void testRemoveCard() {
        Card c1 = mock(Card.class);
        Card c2 = mock(Card.class);

        location.playCard(p1, c1);
        location.playCard(p2, c2);

        assertTrue(location.contains(c1));
        assertTrue(location.contains(c2));

        location.removeCard(c1);

        assertFalse(location.contains(c1));
        assertTrue(location.contains(c2));
    }

    @Test
    void testGetPower() {
        Card c1 = mock(Card.class);
        Card c2 = mock(Card.class);

        when(c1.getPower()).thenReturn(3);
        when(c2.getPower()).thenReturn(5);

        when(c1.isRevealed()).thenReturn(true);
        when(c2.isRevealed()).thenReturn(true);

        location.playCard(p1, c1);
        location.playCard(p1, c2);

        assertEquals(8, location.getPower(p1));
        assertEquals(0, location.getPower(p2));
    }

    @Test
    void getWinner_P1WinsByPower() {
        setupPowerForPlayer(p1, 5);
        setupPowerForPlayer(p2, 3);

        assertEquals(p1, location.getWinner(p1, p2));
        // Verifica vitória simples do P1 por maior poder.
    }

    @Test
    void getWinner_P2WinsByPower() {
        setupPowerForPlayer(p1, 2);
        setupPowerForPlayer(p2, 10);

        assertEquals(p2, location.getWinner(p1, p2));
        // Verifica vitória simples do P2 por maior poder.
    }

    @Test
    void getWinner_Draw() {
        setupPowerForPlayer(p1, 5);
        setupPowerForPlayer(p2, 5);

        assertNull(location.getWinner(p1, p2));

        // Verifica se retorna empate (null) quando o poder é igual (mata mutação >=).
    }

    @Test
    void getWinner_BoundaryDifference() {
        setupPowerForPlayer(p1, 6);
        setupPowerForPlayer(p2, 5);

        assertEquals(p1, location.getWinner(p1, p2));

        // Verifica a condição de vitória por diferença mínima (fronteira).
    }

    private void setupPowerForPlayer(Player p, int power) {
        Card c = mock(Card.class);
        when(c.getPower()).thenReturn(power);
        when(c.isRevealed()).thenReturn(true);
        location.playCard(p, c);
    }
}