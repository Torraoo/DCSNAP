package dcsnap.ability.targeting.filter;

import dcsnap.model.Game;
import dcsnap.model.Target;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

public class NoFilterTest {

    @Test
    void filter_ReturnSameList(){
        List<Target> targets = List.of(mock(Target.class), mock(Target.class));
        NoFilter filter = new NoFilter();

        List<Target> result = filter.filter(mock(Game.class), targets);
        assertEquals(targets, result);

        // Verifica se o filtro retorna a lista exata que recebeu, sem alterações.
    }
}
