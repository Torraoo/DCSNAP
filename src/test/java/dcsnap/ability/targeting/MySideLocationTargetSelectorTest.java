package dcsnap.ability.targeting;

import dcsnap.ability.targeting.selector.MySideLocationTargetSelector;
import dcsnap.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class MySideLocationTargetSelectorTest {

    private Game game;
    private Board board;
    private Location mockLocation;
    private Card sourceCard;
    private Player owner;
    private Player opponent;
    private MySideLocationTargetSelector selector;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        board = mock(Board.class);
        mockLocation = mock(Location.class);
        sourceCard = mock(Card.class);
        owner = mock(Player.class);
        opponent = mock(Player.class);
        selector = new MySideLocationTargetSelector();

        when(game.getBoard()).thenReturn(board);
        when(board.getLocations()).thenReturn(List.of(mockLocation));
        when(game.getOwnerof(sourceCard)).thenReturn(owner);
        when(mockLocation.contains(sourceCard)).thenReturn(true);
    }

    @Test
    void selectTargets_SelectsOnlyOwnersCardsInSameLocation() {
        Card myCardA = mock(Card.class);
        Card opponentCardB = mock(Card.class);

        when(game.getOwnerof(myCardA)).thenReturn(owner);
        when(game.getOwnerof(opponentCardB)).thenReturn(opponent);

        List<Card> allCardsInLocation = new ArrayList<>();
        allCardsInLocation.add(sourceCard);
        allCardsInLocation.add(myCardA);
        allCardsInLocation.add(opponentCardB);
        when(mockLocation.getAllCards()).thenReturn(allCardsInLocation);

        List<Target> targets = selector.selectTargets(game, sourceCard);

        assertEquals(2, targets.size());
        assertTrue(targets.contains(sourceCard));
        assertTrue(targets.contains(myCardA));
        assertTrue(!targets.contains(opponentCardB));

        // Testa se APENAS as cartas do DONO que estão na MESMA LOCALIZAÇÃO foram escolhidas (adicionadas aos targets)
    }

    @Test
    void selectTargets_SourceCardNotInAnyLocation_ReturnsEmptyList() {
        when(mockLocation.contains(sourceCard)).thenReturn(false);

        List<Target> targets = selector.selectTargets(game, sourceCard);
        assertTrue(targets.isEmpty());
        verify(mockLocation, never()).getAllCards();

        // Testa o caso onde a carta NÃO está em nenhuma localização (deve retornar a lista targets vazia)
    }

    @Test
    void selectTargets_NoOwner_ReturnsEmptyList() {
        when(game.getOwnerof(sourceCard)).thenReturn(null);

        List<Target> targets = selector.selectTargets(game, sourceCard);

        assertTrue(targets.isEmpty());

        // Testa o caso onde a carta NÃO TEM DONO
    }
}