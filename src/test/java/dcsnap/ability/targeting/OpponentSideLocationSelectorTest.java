package dcsnap.ability.targeting;

import dcsnap.ability.targeting.selector.OpponentSideLocationSelector;
import dcsnap.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class OpponentSideLocationSelectorTest {

    private Game game;
    private Board board;
    private Location mockLocation;
    private Card source;
    private Player p1;
    private Player p2;
    private OpponentSideLocationSelector selector;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        board = mock(Board.class);
        mockLocation = mock(Location.class);
        source = mock(Card.class);
        selector = new OpponentSideLocationSelector();

        p1 = new Player("Player1");
        p2 = new Player("Player2");

        when(game.getBoard()).thenReturn(board);
        when(board.getLocations()).thenReturn(List.of(mockLocation));
        when(game.getPlayer1()).thenReturn(p1);
        when(game.getPlayer2()).thenReturn(p2);
        when(mockLocation.contains(source)).thenReturn(true);
    }

    @Test
    void selectTargets_SourceOwnedByPlayer1_SelectsPlayer2CardsInSameLocation() {
        when(game.getOwnerof(source)).thenReturn(p1);

        Card opponentCardA = mock(Card.class);
        Card opponentCardB = mock(Card.class);
        List<Card> opponentCardsInLocation = List.of(opponentCardA, opponentCardB);
        when(mockLocation.getCards(p2)).thenReturn(opponentCardsInLocation);

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(2, targets.size());
        assertTrue(targets.contains(opponentCardA));
        assertTrue(targets.contains(opponentCardB));
        verify(mockLocation).getCards(p2);

        // Testa quando o owner é o Player1 - só deve selecionar cartas do Player2
    }

    @Test
    void selectTargets_SourceOwnedByPlayer2_SelectsPlayer1CardsInSameLocation() {
        when(game.getOwnerof(source)).thenReturn(p2);

        Card opponentCardA = mock(Card.class);
        List<Card> opponentCardsInLocation = List.of(opponentCardA);
        when(mockLocation.getCards(p1)).thenReturn(opponentCardsInLocation);

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(1, targets.size());
        assertTrue(targets.contains(opponentCardA));
        verify(mockLocation).getCards(p1);

        // Testa quando o owner é o Player2 - só deve selecionar cartas do Player1
    }

    @Test
    void selectTargets_SourceCardNotInAnyLocation_ReturnsEmptyList() {
        when(game.getOwnerof(source)).thenReturn(p1);
        when(mockLocation.contains(source)).thenReturn(false);

        List<Target> targets = selector.selectTargets(game, source);

        assertTrue(targets.isEmpty());
        verify(mockLocation, never()).getCards(any());

        // Verifica que targets está vazio quando o opponent NÃO tem nenhuma carta naquela localização
    }

    @Test
    void selectTargets_NoOwner_ReturnsEmptyList() {
        when(game.getOwnerof(source)).thenReturn(null);

        List<Target> targets = selector.selectTargets(game, source);

        assertTrue(targets.isEmpty());
        verify(mockLocation, never()).getCards(any());
    }
    // Testa quando a carta NÃO TEM DONO (deve retornar a lista targets vazia)

}