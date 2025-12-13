package dcsnap.ability.targeting;

import dcsnap.ability.ComparisonType;
import dcsnap.ability.targeting.condition.ComparePowerTargetCondition;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ComparePowerTargetConditionTest {

    private Game game;
    private Card source;
    private Card target;
    private final int AMOUNT = 10;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        source = mock(Card.class);
        target = mock(Card.class);
    }

    @Test
    void matches_LESS_WhenCurrentIsLower() {
        when(target.getPower()).thenReturn(8);
        ComparePowerTargetCondition condition = new ComparePowerTargetCondition(ComparisonType.LESS, AMOUNT);
        assertTrue(condition.matches(game, source, target));

        // Testa se a condição LESS retorna TRUE quando o poder é MENOR que o valor de comparação
    }

    @Test
    void doesNotMatch_LESS_WhenCurrentIsEqualOrHigher() {
        when(target.getPower()).thenReturn(10);
        ComparePowerTargetCondition condition = new ComparePowerTargetCondition(ComparisonType.LESS, AMOUNT);
        assertFalse(condition.matches(game, source, target));

        // Testa se a condição LESS retorna FALSE quando o poder é IGUAL ou MAIOR que o valor de comparação
    }

    @Test
    void matches_MORE_WhenCurrentIsHigher() {
        when(target.getPower()).thenReturn(12);
        ComparePowerTargetCondition condition = new ComparePowerTargetCondition(ComparisonType.MORE, AMOUNT);
        assertTrue(condition.matches(game, source, target));

        // Testa se a condição MORE retorna TRUE quando o poder é MAIOR que o valor de comparação
    }

    @Test
    void matches_EQUAL_WhenCurrentIsEqual() {
        when(target.getPower()).thenReturn(AMOUNT);
        ComparePowerTargetCondition condition = new ComparePowerTargetCondition(ComparisonType.EQUAL, AMOUNT);
        assertTrue(condition.matches(game, source, target));

        // Testa se a condição EQUAL retorna TRUE quando o poder é IGUAL ao valor de comparação
    }

    @Test
    void matches_WrongTargetType_ReturnsFalse() {
        Target nonCardTarget = mock(Target.class);
        ComparePowerTargetCondition condition = new ComparePowerTargetCondition(ComparisonType.MORE, AMOUNT);
        assertFalse(condition.matches(game, source, nonCardTarget));

        // Testa se retorna FALSE quando o alvo NÃO é uma carta (não tem poder)
    }
}