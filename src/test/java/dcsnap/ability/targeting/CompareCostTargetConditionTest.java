package dcsnap.ability.targeting;

import dcsnap.ability.ComparisonType;
import dcsnap.ability.targeting.condition.CompareCostTargetCondition;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CompareCostTargetConditionTest {

    private Game game;
    private Card source;
    private Card target;
    private final int AMOUNT = 3;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        source = mock(Card.class);
        target = mock(Card.class);
    }

    @Test
    void matches_LESS_WhenCurrentIsLower() {
        when(target.getCost()).thenReturn(1);
        CompareCostTargetCondition condition = new CompareCostTargetCondition(ComparisonType.LESS, AMOUNT);
        assertTrue(condition.matches(game, source, target));

        // Testa se a condição LESS retorna TRUE quando o custo é MENOR que o valor de comparação.
    }

    @Test
    void matches_MORE_WhenCurrentIsHigher() {
        when(target.getCost()).thenReturn(5);
        CompareCostTargetCondition condition = new CompareCostTargetCondition(ComparisonType.MORE, AMOUNT);
        assertTrue(condition.matches(game, source, target));

        // Testa se a condição MORE retorna TRUE quando o custo é MAIOR que o valor de comparação.
    }

    @Test
    void matches_EQUAL_WhenCurrentIsEqual() {
        when(target.getCost()).thenReturn(AMOUNT);
        CompareCostTargetCondition condition = new CompareCostTargetCondition(ComparisonType.EQUAL, AMOUNT);
        assertTrue(condition.matches(game, source, target));

        // Testa se a condição EQUAL retorna TRUE quando o custo é IGUAL ao valor de comparação.
    }

    @Test
    void matches_LESS_WhenCurrentIsBoundary() {
        when(target.getCost()).thenReturn(AMOUNT - 1);
        CompareCostTargetCondition condition = new CompareCostTargetCondition(ComparisonType.LESS, AMOUNT);
        assertTrue(condition.matches(game, source, target));

        // Testa se LESS retorna TRUE quando o custo é exatamente o limite inferior.
    }

    @Test
    void matches_LESS_WhenCurrentIsEqual() {
        when(target.getCost()).thenReturn(AMOUNT);
        CompareCostTargetCondition condition = new CompareCostTargetCondition(ComparisonType.LESS, AMOUNT);
        assertFalse(condition.matches(game, source, target));

        // Testa se LESS retorna FALSE quando o custo é IGUAL ao limite.
    }

    @Test
    void matches_MORE_WhenCurrentIsBoundary() {
        when(target.getCost()).thenReturn(AMOUNT + 1);
        CompareCostTargetCondition condition = new CompareCostTargetCondition(ComparisonType.MORE, AMOUNT);
        assertTrue(condition.matches(game, source, target));

        // Testa se MORE retorna TRUE quando o custo é exatamente o limite superior.
    }

    @Test
    void matches_MORE_WhenCurrentIsEqual() {
        when(target.getCost()).thenReturn(AMOUNT);
        CompareCostTargetCondition condition = new CompareCostTargetCondition(ComparisonType.MORE, AMOUNT);
        assertFalse(condition.matches(game, source, target));

        // Testa se MORE retorna FALSE quando o custo é IGUAL ao limite.
    }

    @Test
    void doesNotMatch_LESS_WhenCurrentIsEqualOrHigher() {
        when(target.getCost()).thenReturn(3);
        CompareCostTargetCondition condition = new CompareCostTargetCondition(ComparisonType.LESS, AMOUNT);
        assertFalse(condition.matches(game, source, target));

        // Testa se a condição LESS retorna FALSE quando o custo é IGUAL ou MAIOR.
    }

    @Test
    void matches_WrongTargetType_ReturnsFalse() {
        Target nonCardTarget = mock(Target.class);
        CompareCostTargetCondition condition = new CompareCostTargetCondition(ComparisonType.MORE, AMOUNT);
        assertFalse(condition.matches(game, source, nonCardTarget));

        // Testa se retorna FALSE quando o alvo NÃO é uma carta (não tem custo).
    }
}