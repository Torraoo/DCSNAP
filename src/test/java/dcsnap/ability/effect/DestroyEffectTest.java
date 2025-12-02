package dcsnap.ability.effect;

import dcsnap.model.Board;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;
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

        // Verifica se a carta alvo é removida do board.
    }

    @Test
    void activate_NonCardTarget_DoesNothing() {
        Target nonCardTarget = mock(Target.class);
        effect.activate(game, source, nonCardTarget);
        verify(board, never()).removeCard(any());

        // Verifica se o efeito é ignorado se o alvo não for uma Card.
    }

    @Test
    void activate_NoBoard_DoesNothing(){
        Game gameWithoutBoard = mock(Game.class);
        when(gameWithoutBoard.getBoard()).thenReturn(null);

        effect.activate(gameWithoutBoard, source, target);

        verify(board, never()).removeCard(any());

        // Verifica que o removeCard nunca é chamado e se o efeito é ignorado se o Game não tiver Board.
    }
}
