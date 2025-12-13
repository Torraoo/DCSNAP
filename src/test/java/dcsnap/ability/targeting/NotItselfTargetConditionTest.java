package dcsnap.ability.targeting;

import dcsnap.ability.targeting.condition.NotItselfTargetCondition;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class NotItselfTargetConditionTest {

    private Game game;
    private Card source;
    private Target otherTarget;
    private NotItselfTargetCondition condition;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        source = mock(Card.class);
        otherTarget = mock(Target.class);
        condition = new NotItselfTargetCondition();
    }

    @Test
    void matches_TargetIsNotSource_ReturnsTrue() {
        assertTrue(condition.matches(game, source, otherTarget));

        // Testa quando a carta selecionada é diferente da source
    }

    @Test
    void matches_TargetIsSource_ReturnsFalse() {
        assertFalse(condition.matches(game, source, source));

        // Testa quando a carta selecionada é a mesma da source
    }
}