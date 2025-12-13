package dcsnap.ability.effect;

import dcsnap.ability.TriggerType;
import dcsnap.model.*;
import dcsnap.stats.DestroyStats;
import dcsnap.stats.GameStats;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class DestroyEffectTest {

    private Game game;
    private Board board;
    private Card source;
    private Card target;
    private DestroyEffect effect;
    private GameStats gameStats;
    private TurnManager turnManager;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        board = mock(Board.class);
        source = mock(Card.class);
        target = mock(Card.class);
        effect = new DestroyEffect();
        gameStats = mock(GameStats.class);
        turnManager = mock(TurnManager.class);

        when(game.getBoard()).thenReturn(board);
        when(game.getGameStats()).thenReturn(gameStats);
        when(gameStats.getDestroyStats()).thenReturn(mock(DestroyStats.class));
        when(game.getTurnManager()).thenReturn(turnManager);
        when(turnManager.getRoundNumber()).thenReturn(1);
    }

    @Test
    void activateDestroyCard(){
        effect.activate(game, source, target);

        verify(target).activate(game, TriggerType.ON_DESTROY);
        verify(board).removeCard(target);

        // Verifica se a carta ativa o trigger, é removida e se não ocorre erro de estatística.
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

        // Verifica que o removeCard nunca é chamado se o Game não tiver Board.
    }
}