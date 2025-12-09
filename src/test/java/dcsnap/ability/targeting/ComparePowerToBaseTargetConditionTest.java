package dcsnap.ability.targeting;

import dcsnap.ability.ComparisonType;
import dcsnap.ability.targeting.condition.ComparePowerToBaseTargetCondition;
import dcsnap.model.Card;
import dcsnap.model.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ComparePowerToBaseTargetConditionTest {

    private Game game;
    private Card source;
    private Card target;
    private final int BASE_POWER = 5;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        source = mock(Card.class);
        target = mock(Card.class);
        when(target.getBasePower()).thenReturn(BASE_POWER);
    }

    @Test
    void matches_LESS_WhenCurrentIsLower() {
        when(target.getPower()).thenReturn(3);
        ComparePowerToBaseTargetCondition condition = new ComparePowerToBaseTargetCondition(ComparisonType.LESS);
        assertTrue(condition.matches(game, source, target));
        // Testa se a condição LESS (menor que) retorna TRUE quando o poder atual é menor que o poder base
    }

    @Test
    void matches_MORE_WhenCurrentIsHigher() {
        when(target.getPower()).thenReturn(7);
        ComparePowerToBaseTargetCondition condition = new ComparePowerToBaseTargetCondition(ComparisonType.MORE);
        assertTrue(condition.matches(game, source, target));
        // Testa se a condição MORE (maior que) retorna TRUE quando o poder atual é maior que o poder base
    }

    @Test
    void matches_EQUAL_WhenCurrentIsEqual() {
        when(target.getPower()).thenReturn(BASE_POWER);
        ComparePowerToBaseTargetCondition condition = new ComparePowerToBaseTargetCondition(ComparisonType.EQUAL);
        assertTrue(condition.matches(game, source, target));
        // Testa se a condição EQUAL (igual a) retorna TRUE quando o poder atual é igual ao poder base
    }

    @Test
    void doesNotMatch_LESS_WhenCurrentIsHigher() {
        when(target.getPower()).thenReturn(7);
        ComparePowerToBaseTargetCondition condition = new ComparePowerToBaseTargetCondition(ComparisonType.LESS);
        assertFalse(condition.matches(game, source, target));
        // Testa se a condição LESS (menor que) retorna FALSE quando o poder atual é maior que o poder base
    }
}