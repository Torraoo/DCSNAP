package dcsnap.ability.targeting;

import dcsnap.ability.ComparisonType;
import dcsnap.ability.targeting.condition.CompareCostToBaseTargetCondition;
import dcsnap.model.Card;
import dcsnap.model.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.*;

public class CompareCostToBaseTargetConditionTest {
    private Game game;
    private Card source;
    private Card target;
    private final int BASE_COST = 3;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        source = mock(Card.class);
        target = mock(Card.class);
        when(target.getBaseCost()).thenReturn(BASE_COST);
    }

    @Test
    void matches_LESS_WhenCurrentIsLower() {
        when(target.getCost()).thenReturn(1);
        CompareCostToBaseTargetCondition condition = new CompareCostToBaseTargetCondition(ComparisonType.LESS);
        assertTrue(condition.matches(game, source, target));
        // Testa se a condição LESS (menor que) retorna TRUE quando o custo atual é menor que o custo base
    }

    @Test
    void matches_MORE_WhenCurrentIsHigher() {
        when(target.getCost()).thenReturn(5);
        CompareCostToBaseTargetCondition condition = new CompareCostToBaseTargetCondition(ComparisonType.MORE);
        assertTrue(condition.matches(game, source, target));
        // Testa se a condição MORE (maior que) retorna TRUE quando o custo atual é maior que o custo base
    }

    @Test
    void matches_EQUAL_WhenCurrentIsEqual() {
        when(target.getCost()).thenReturn(BASE_COST);
        CompareCostToBaseTargetCondition condition = new CompareCostToBaseTargetCondition(ComparisonType.EQUAL);
        assertTrue(condition.matches(game, source, target));
        // Testa se a condição EQUAL (igual a) retorna TRUE quando o custo atual é igual ao custo base
    }

    @Test
    void doesNotMatch_MORE_WhenCurrentIsLower() {
        when(target.getCost()).thenReturn(1);
        CompareCostToBaseTargetCondition condition = new CompareCostToBaseTargetCondition(ComparisonType.MORE);
        assertFalse(condition.matches(game, source, target));
        // Testa se a condição MORE (maior que) retorna FALSE quando o custo atual é menor que o custo base
    }
}
