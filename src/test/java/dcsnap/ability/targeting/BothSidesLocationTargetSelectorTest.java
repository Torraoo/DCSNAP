package dcsnap.ability.targeting;

import dcsnap.ability.targeting.selector.BothSidesLocationTargetSelector;
import dcsnap.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class BothSidesLocationTargetSelectorTest {

    private Game game;
    private Board board;
    private Location mockLocation;
    private Card sourceCard;
    private BothSidesLocationTargetSelector selector;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        board = mock(Board.class);
        mockLocation = mock(Location.class);
        sourceCard = mock(Card.class);
        selector = new BothSidesLocationTargetSelector();

        when(game.getBoard()).thenReturn(board);
        when(board.getLocations()).thenReturn(List.of(mockLocation));
        when(mockLocation.contains(sourceCard)).thenReturn(true);
    }

    @Test
    void selectTargets_SelectsAllCardsInSameLocation() {
        Card myCard = mock(Card.class);
        Card opponentCard = mock(Card.class);

        List<Card> allCardsInLocation = List.of(sourceCard, myCard, opponentCard);
        when(mockLocation.getAllCards()).thenReturn(allCardsInLocation);

        List<Target> targets = selector.selectTargets(game, sourceCard);

        assertEquals(3, targets.size());
        assertTrue(targets.contains(sourceCard));
        assertTrue(targets.contains(myCard));
        assertTrue(targets.contains(opponentCard));

        // Testa se TODAS as cartas na MESMA LOCALIZAÇÃO foram escolhidas (adicionadas à lista targets)
    }

    @Test
    void selectTargets_SourceCardNotInAnyLocation_ReturnsEmptyList() {
        when(mockLocation.contains(sourceCard)).thenReturn(false);

        List<Target> targets = selector.selectTargets(game, sourceCard);

        assertTrue(targets.isEmpty());
        verify(mockLocation, never()).getAllCards();

        // Testa o caso onde não existem cartas naquela localização
    }
}