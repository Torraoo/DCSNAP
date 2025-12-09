package dcsnap.ability.targeting;

import dcsnap.ability.targeting.condition.RandomizeTargetCondition;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RandomizeTargetConditionTest {

    private Game game;
    private Card source;
    private Target target;
    private static final int ITERATIONS = 10000;
    private static final double ALLOWED_ERROR = 0.05;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        source = mock(Card.class);
        target = mock(Card.class);
    }

    @Test
    void test0PercentChance() {
        RandomizeTargetCondition condition = new RandomizeTargetCondition(0);
        for (int i = 0; i < 100; i++) {
            assertFalse(condition.matches(game, source, target));
        }
        // Testa com 0% -> é suposto nunca acontecer
    }

    @Test
    void test100PercentChance() {
        RandomizeTargetCondition condition = new RandomizeTargetCondition(100);
        for (int i = 0; i < 100; i++) {
            assertTrue(condition.matches(game, source, target));
        }
        // Testa com 100% -> é suposto acontecer sempre

    }

    @Test
    void test50PercentChanceDistribution() {
        int targetPercentage = 50;
        RandomizeTargetCondition condition = new RandomizeTargetCondition(targetPercentage);
        int successfulMatches = 0;

        for (int i = 0; i < ITERATIONS; i++) {
            if (condition.matches(game, source, target)) {
                successfulMatches++;
            }
        }

        double successRate = (double) successfulMatches / ITERATIONS;
        double expectedRate = targetPercentage / 100.0;

        assertTrue(successRate >= expectedRate - ALLOWED_ERROR && successRate <= expectedRate + ALLOWED_ERROR);

        // Executa 10.000 vezes para ter uma boa amostra estatística, calcula a taxa de sucesso e verifica de acordo com o
        // ALLOWED_ERROR se a margem de erro é aceitãvel
    }

    @Test
    void testInvalidPercentageThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new RandomizeTargetCondition(101));
        assertThrows(IllegalArgumentException.class, () -> new RandomizeTargetCondition(-1));
        // Testa uma percentagem inválida (101 e -1 no caso)
    }
}