package dcsnap.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BoardTest {

    private Location left;
    private Location middle;
    private Location right;
    private Board board;
    private Player player;
    private Player p1, p2;
    private Card c1;
    private Card c2;
    private Card c3;
    private Card c4;
    private Card c5;
    private Card c6;

    @BeforeEach
    void setUp() {
        left = mock(Location.class);
        middle = mock(Location.class);
        right = mock(Location.class);

        board = new Board(left, middle, right);

        player = mock(Player.class);
        p1 = mock(Player.class);
        p2 = mock(Player.class);
        c1 = mock(Card.class);
        c2 = mock(Card.class);
        c3 = mock(Card.class);
        c4 = mock(Card.class);
        c5 = mock(Card.class);
        c6 = mock(Card.class);
    }

    @Test
    void testGetters() {
        assertSame(left, board.getLeft());
        assertSame(middle, board.getMiddle());
        assertSame(right, board.getRight());

        // Verifica se os getters retornam as instâncias corretas das localizações.
    }

    @Test
    void testGetLocations() {
        List<Location> locations = board.getLocations();

        assertEquals(3, locations.size());
        assertSame(left, locations.get(0));
        assertSame(middle, locations.get(1));
        assertSame(right, locations.get(2));

        // Verifica se a lista de localizações contém as 3 esperadas na ordem correta.
    }

    @Test
    void testGetLocationByIndex() {
        assertSame(left, board.getLocation(0));
        assertSame(middle, board.getLocation(1));
        assertSame(right, board.getLocation(2));

        // Verifica o acesso às localizações por índice.
    }

    @Test
    void testGetLocationInvalidIndexThrows() {
        assertThrows(IllegalArgumentException.class, () -> board.getLocation(-1));
        assertThrows(IllegalArgumentException.class, () -> board.getLocation(3));

        // Verifica se índices inválidos lançam exceção.
    }

    @Test
    void testGetCardsAggregatesFromAllLocationsForPlayer() {
        when(left.getCards(player)).thenReturn(List.of(c1, c2));
        when(middle.getCards(player)).thenReturn(List.of(c3));
        when(right.getCards(player)).thenReturn(List.of(c4, c5, c6));

        List<Card> cards = board.getCards(player);

        assertEquals(6, cards.size());
        assertTrue(cards.containsAll(List.of(c1, c2, c3, c4, c5, c6)));

        // Verifica se o método agrega corretamente as cartas de todas as localizações para um jogador.
    }

    @Test
    void testGetAllCardsAggregatesFromAllLocations() {
        when(left.getAllCards()).thenReturn(List.of(c1, c2));
        when(middle.getAllCards()).thenReturn(List.of(c3));
        when(right.getAllCards()).thenReturn(List.of(c4, c5));

        List<Card> all = board.getAllCards();

        assertEquals(5, all.size());
        assertTrue(all.containsAll(List.of(c1, c2, c3, c4, c5)));

        // Verifica se o método retorna todas as cartas presentes no tabuleiro.
    }

    @Test
    void testRemoveCardDelegatesToAllLocations() {
        Card target = mock(Card.class);

        board.removeCard(target);

        verify(left).removeCard(target);
        verify(middle).removeCard(target);
        verify(right).removeCard(target);

        // Verifica se a remoção é propagada para todas as localizações.
    }

    @Test
    void getWinner_P1WinsMoreLocations() {
        when(left.getWinner(p1, p2)).thenReturn(p1);
        when(middle.getWinner(p1, p2)).thenReturn(p1);
        when(right.getWinner(p1, p2)).thenReturn(p2);

        // Stubs para evitar NullPointerException nas somas (mesmo que não afetem o resultado daqui)
        when(left.getPower(any())).thenReturn(0);
        when(middle.getPower(any())).thenReturn(0);
        when(right.getPower(any())).thenReturn(0);

        assertEquals(p1, board.getWinner(p1, p2));

        // Verifica se P1 ganha ao conquistar a maioria das localizações (2 vs 1).
    }

    @Test
    void getWinner_TieLocations_P1WinsTotalPower() {
        when(left.getWinner(p1, p2)).thenReturn(p1);
        when(middle.getWinner(p1, p2)).thenReturn(p2);
        when(right.getWinner(p1, p2)).thenReturn(null);

        when(left.getPower(p1)).thenReturn(20); when(left.getPower(p2)).thenReturn(0);
        when(middle.getPower(p1)).thenReturn(0); when(middle.getPower(p2)).thenReturn(10);
        when(right.getPower(p1)).thenReturn(5); when(right.getPower(p2)).thenReturn(5);

        assertEquals(p1, board.getWinner(p1, p2));
        // Verifica o critério de desempate por poder total quando as localizações estão empatadas.
    }

    @Test
    void getWinner_TotalTie() {
        when(left.getWinner(p1, p2)).thenReturn(p1);
        when(middle.getWinner(p1, p2)).thenReturn(p2);
        when(right.getWinner(p1, p2)).thenReturn(null);

        when(left.getPower(p1)).thenReturn(10); when(left.getPower(p2)).thenReturn(0);
        when(middle.getPower(p1)).thenReturn(0); when(middle.getPower(p2)).thenReturn(10);
        when(right.getPower(p1)).thenReturn(5); when(right.getPower(p2)).thenReturn(5);

        assertNull(board.getWinner(p1, p2));

        // Verifica se retorna empate (null) quando os valores dão igual.
    }
}