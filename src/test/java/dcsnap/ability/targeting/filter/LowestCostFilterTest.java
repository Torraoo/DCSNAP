package dcsnap.ability.targeting.filter;

import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class LowestCostFilterTest {

    @Test
    void filter_ReturnsLowestCostCard() {
        Card c1 = mock(Card.class); when(c1.getCost()).thenReturn(5);
        Card c2 = mock(Card.class); when(c2.getCost()).thenReturn(1);
        Card c3 = mock(Card.class); when(c3.getCost()).thenReturn(2);

        LowestCostFilter filter = new LowestCostFilter(1);
        List<Target> result = filter.filter(mock(Game.class), List.of(c1, c2, c3));

        assertEquals(1, result.size());
        assertEquals(c2, result.get(0));

        // Verifica se o filtro retorna apenas a carta com o menor custo (1).
    }

}