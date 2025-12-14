package dcsnap.ability.targeting.filter;

import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

public class RandomNFilterTest {

    @Test
    void filter_SelectsNItems() {
        Target t1 = mock(Card.class);
        Target t2 = mock(Card.class);
        Target t3 = mock(Card.class);

        RandomNFilter filter = new RandomNFilter(2);
        List<Target> result = filter.filter(mock(Game.class), List.of(t1, t2, t3));

        assertEquals(2, result.size());

        // Verifica se o filtro reduz uma lista de 3 itens para 2 itens aleatórios.
    }

    @Test
    void filter_ListSmallerThanN_ReturnsAll() {
        Target t1 = mock(Card.class);
        RandomNFilter filter = new RandomNFilter(5);
        List<Target> result = filter.filter(mock(Game.class), List.of(t1));

        assertEquals(1, result.size());
        assertEquals(t1, result.get(0));

        // Verifica se retorna a lista original caso o tamanho seja menor que o N solicitado.
    }

}