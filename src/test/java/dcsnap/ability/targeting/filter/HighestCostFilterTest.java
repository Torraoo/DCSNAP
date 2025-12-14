package dcsnap.ability.targeting.filter;

import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;


public class HighestCostFilterTest {
    @Test
    void filter_ReturnsHighestCostCard() {
        Card c1 = mock(Card.class); when(c1.getCost()).thenReturn(1);
        Card c2 = mock(Card.class); when(c2.getCost()).thenReturn(6);
        Card c3 = mock(Card.class); when(c3.getCost()).thenReturn(3);

        HighestCostFilter filter = new HighestCostFilter(1);
        List<Target> result = filter.filter(mock(Game.class), List.of(c1, c2, c3));

        assertEquals(1, result.size());
        assertEquals(c2, result.get(0));
        // Verifica se o filtro retorna apenas a carta com o maior custo (6).
    }

    @Test
    void filter_ReturnsMultipleIfTied() {
        Card c1 = mock(Card.class); when(c1.getCost()).thenReturn(5);
        Card c2 = mock(Card.class); when(c2.getCost()).thenReturn(5);

        // Pede 2 cartas, ambas têm o custo mais alto
        HighestCostFilter filter = new HighestCostFilter(2);
        List<Target> result = filter.filter(mock(Game.class), List.of(c1, c2));

        assertEquals(2, result.size());
        assertTrue(result.contains(c1) && result.contains(c2));

        // Verifica se retorna ambas as cartas se tiverem o mesmo custo máximo e o limite permitir.
    }
}
