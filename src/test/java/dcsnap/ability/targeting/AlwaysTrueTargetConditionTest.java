package dcsnap.ability.targeting;

import dcsnap.ability.targeting.condition.AlwaysTrueTargetCondition;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class AlwaysTrueTargetConditionTest {

    private Game game;
    private Card source;
    private Target target;
    private AlwaysTrueTargetCondition condition;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        source = mock(Card.class);
        target = mock(Card.class);
        condition = new AlwaysTrueTargetCondition();
    }

    @Test
    void matches_ShouldAlwaysReturnTrue() {
        assertTrue(condition.matches(game, source, target));
    }
}