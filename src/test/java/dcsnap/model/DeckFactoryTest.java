package dcsnap.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DeckFactoryTest {

    private static final int EXPECTED_DECK_SIZE = 12;

    @Test
    void createSpeedstersDeck_ReturnsCorrectSizeAndName() {
        Deck deck = DeckFactory.createSpeedstersDeck();
        assertNotNull(deck);
        assertEquals("Speedsters", deck.getName());
        assertEquals(EXPECTED_DECK_SIZE, deck.getCards().size());
    }

    @Test
    void createDestroyDeck_ReturnsCorrectSizeAndName() {
        Deck deck = DeckFactory.createDestroyDeck();
        assertNotNull(deck);
        assertEquals("Destroy Deck", deck.getName());
        assertEquals(EXPECTED_DECK_SIZE, deck.getCards().size());
    }

    @Test
    void createClogDeck_ReturnsCorrectSizeAndName() {
        Deck deck = DeckFactory.createClogDeck();
        assertNotNull(deck);
        assertEquals("Clog deck", deck.getName());
        assertEquals(EXPECTED_DECK_SIZE, deck.getCards().size());
    }

    @Test
    void createZooDeck_ReturnsCorrectSizeAndName() {
        Deck deck = DeckFactory.createZooDeck();
        assertNotNull(deck);
        assertEquals("Zoo Deck", deck.getName());
        assertEquals(EXPECTED_DECK_SIZE, deck.getCards().size());
    }

    @Test
    void createBounceDeck_ReturnsCorrectSizeAndName() {
        Deck deck = DeckFactory.createBounceDeck();
        assertNotNull(deck);
        assertEquals("Bounce Deck", deck.getName());
        assertEquals(EXPECTED_DECK_SIZE, deck.getCards().size());
    }

    @Test
    void getPrebuiltDecks_ReturnsAllDecksInOrder() {
        List<Deck> decks = DeckFactory.getPrebuiltDecks();

        assertEquals(5, decks.size());
        assertEquals("Speedsters", decks.get(0).getName());
        assertEquals("Destroy Deck", decks.get(1).getName());
        assertEquals("Clog deck", decks.get(2).getName());
        assertEquals("Zoo Deck", decks.get(3).getName());
        assertEquals("Bounce Deck", decks.get(4).getName());

        for (Deck d : decks) {
            assertEquals(EXPECTED_DECK_SIZE, d.getCards().size());
        }
    }
}
