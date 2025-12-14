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

        // Verifica se o deck de Speedsters tem o nome correto e contém 12 cartas.
    }

    @Test
    void createDestroyDeck_ReturnsCorrectSizeAndName() {
        Deck deck = DeckFactory.createDestroyDeck();

        assertNotNull(deck);
        assertEquals("Destroy Deck", deck.getName());
        assertEquals(EXPECTED_DECK_SIZE, deck.getCards().size());

        // Verifica se o deck de Destroy tem o nome correto e contém 12 cartas.
    }

    @Test
    void getPrebuiltDecks_ReturnsBothDecks() {
        List<Deck> decks = DeckFactory.getPrebuiltDecks();

        assertEquals(2, decks.size());
        assertEquals("Speedsters", decks.get(0).getName());
        assertEquals("Destroy Deck", decks.get(1).getName());

        // Verifica se a lista de decks pré-construídos contém os dois decks esperados.
    }
}