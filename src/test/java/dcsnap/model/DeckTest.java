package dcsnap.model;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DeckTest {

    @Test
    void constructor_SetsFieldsCorrectly() {
        Card mockCard = Mockito.mock(Card.class);
        List<Card> cards = List.of(mockCard);

        Deck deck = new Deck("Meu Deck", "Descrição Teste", cards);

        assertEquals("Meu Deck", deck.getName());
        assertEquals("Descrição Teste", deck.getDescription());
        assertEquals(1, deck.getCards().size());
        assertEquals(mockCard, deck.getCards().get(0));

        // Verifica se o construtor define corretamente o nome, a descrição e a lista de cartas do deck.
    }

    @Test
    void deck_IsDefensiveCopy() {
        Card mockCard = Mockito.mock(Card.class);
        List<Card> originalList = new ArrayList<>();
        originalList.add(mockCard);

        Deck deck = new Deck("Deck", "Desc", originalList);

        originalList.clear();

        assertEquals(1, deck.getCards().size());

        // Verifica se o deck cria uma cópia defensiva da lista de cartas original, garantindo isolamento.
    }

    @Test
    void getCards_ReturnsImmutableList() {
        Card mockCard = Mockito.mock(Card.class);
        Deck deck = new Deck("Deck", "Desc", List.of(mockCard));

        List<Card> fromDeck = deck.getCards();

        assertThrows(UnsupportedOperationException.class, () -> fromDeck.add(mockCard));

        // Verifica se a lista de cartas retornada pelo getter é imutável.
    }
}