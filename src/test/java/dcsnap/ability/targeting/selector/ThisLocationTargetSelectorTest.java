package dcsnap.ability.targeting.selector;

import dcsnap.model.Board;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Location;
import dcsnap.model.Target;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class ThisLocationTargetSelectorTest {

    @Test
    void selectTargets_ReturnsLocationOfSourceCard() {
        Game mockGame = Mockito.mock(Game.class);
        Board mockBoard = Mockito.mock(Board.class);
        Card mockSourceCard = Mockito.mock(Card.class);
        Location mockLocation = Mockito.mock(Location.class);

        when(mockGame.getBoard()).thenReturn(mockBoard);
        when(mockBoard.getLocationOf(mockSourceCard)).thenReturn(mockLocation);

        ThisLocationTargetSelector selector = new ThisLocationTargetSelector();
        List<Target> targets = selector.selectTargets(mockGame, mockSourceCard);

        assertEquals(1, targets.size());
        assertEquals(mockLocation, targets.get(0));

        // Verifica se o seletor retorna corretamente a localização onde a carta de origem está jogada atualmente.
    }


}