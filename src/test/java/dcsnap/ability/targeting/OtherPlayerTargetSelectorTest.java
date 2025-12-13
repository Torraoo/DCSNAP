package dcsnap.ability.targeting;

import dcsnap.ability.targeting.selector.OtherPlayerTargetSelector;
import dcsnap.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class OtherPlayerTargetSelectorTest {

    private Game game;
    private Card source;
    private Player p1;
    private Player p2;
    private OtherPlayerTargetSelector selector;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        source = mock(Card.class);
        selector = new OtherPlayerTargetSelector();
        p1 = new Player("Player 1");
        p2 = new Player("Player 2");

        when(game.getPlayer1()).thenReturn(p1);
        when(game.getPlayer2()).thenReturn(p2);
    }

    @Test
    void SelectOwnerPlayer1Target(){
        when(game.getOwnerof(source)).thenReturn(p1);

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(1, targets.size());
        assertEquals(p2, targets.get(0));
        assertTrue(targets.get(0) instanceof Player);
    }

    @Test
    void SelectOwnerPlayer2Target(){
        when(game.getOwnerof(source)).thenReturn(p2);

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(1, targets.size());
        assertEquals(p1, targets.get(0));
    }

    @Test
    void selectTargets_NoOwner() {
        when(game.getOwnerof(source)).thenReturn(null);

        List<Target> targets = selector.selectTargets(game, source);

        assertTrue(targets.isEmpty());
    }
}
