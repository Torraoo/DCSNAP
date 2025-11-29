package dcsnap.ability.effect;

import dcsnap.model.Board;
import dcsnap.model.Card;
import dcsnap.model.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class DestroyEffectTest {

    private Game game;
    private Board board;
    private Card source;
    private Card target;
    private DestroyEffect effect;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        board = mock(Board.class);
        source = mock(Card.class);
        target = mock(Card.class);
        effect = new DestroyEffect();

        when(game.getBoard()).thenReturn(board);
    }

    @Test
    void activateDestroyCard(){
        effect.activate(game, source, target);
        verify(board).removeCard(target);
    }
}
