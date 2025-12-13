package dcsnap.ability.targeting;

import dcsnap.ability.targeting.selector.MyPlayerTargetSelector;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Player;
import dcsnap.model.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class MyPlayerTargetSelectorTest {

    private Game game;
    private Card source;
    private Player expectedPlayer;
    private MyPlayerTargetSelector selector;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        source = mock(Card.class);
        expectedPlayer = new Player("TestPlayer");
        selector = new MyPlayerTargetSelector();
    }

    @Test
    void SelectPlayer(){
        when(game.getOwnerof(source)).thenReturn(expectedPlayer);

        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(1, targets.size());
        assertEquals(expectedPlayer, targets.get(0));
        assertTrue(targets.get(0) instanceof Player);
    }

    @Test
    void SelectPlayerNoOwner(){
        when(game.getOwnerof(source)).thenReturn(null);

        List<Target> targets = selector.selectTargets(game, source);

        assertTrue(targets.isEmpty());
    }
}
