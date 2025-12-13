package dcsnap.ability.targeting;

import dcsnap.ability.targeting.selector.SelectSelf;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class SelectSelfTest {
    private Game game;
    private Card source;
    private SelectSelf selector;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        source = mock(Card.class);
        selector = new SelectSelf();
    }

    @Test
    void selectSelfeCardInTargets(){
        List<Target> targets = selector.selectTargets(game, source);

        assertEquals(1, targets.size());
        assertEquals(source, targets.get(0));
        //verifica se a carta que retornou dos targets é exatamente a source Card
    }
}

