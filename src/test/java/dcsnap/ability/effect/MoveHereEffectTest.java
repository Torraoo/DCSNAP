package dcsnap.ability.effect;

import dcsnap.ability.TriggerType;
import dcsnap.model.*;
import dcsnap.stats.GameStats;
import dcsnap.stats.MovementStats;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class MoveHereEffectTest {

    private Game game;
    private Board board;
    private Card source;
    private Card target;
    private Location destination;
    private Location origin;
    private Player owner;
    private GameStats gameStats;
    private TurnManager turnManager;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        board = mock(Board.class);
        source= mock(Card.class);
        target = mock(Card.class);
        destination = mock(Location.class);
        origin = mock(Location.class);
        owner = mock(Player.class);
        gameStats = mock(GameStats.class);
        turnManager = mock(TurnManager.class);

        when(game.getBoard()).thenReturn(board);
        when(board.getLocationOf(source)).thenReturn(destination);
        when(board.getLocationOf(target)).thenReturn(origin);
        when(game.getOwnerof(target)).thenReturn(owner);
        when(destination.hasSpace(owner)).thenReturn(true);
        when(game.getGameStats()).thenReturn(gameStats);
        when(gameStats.getMovementStats()).thenReturn(mock(MovementStats.class));
        when(game.getTurnManager()).thenReturn(turnManager);
        when(turnManager.getRoundNumber()).thenReturn(1);
    }

    @Test
    void activate_MovesTargetToSourceLocation() {
        MoveHereEffect effect = new MoveHereEffect();
        effect.activate(game, source, target);

        verify(origin).removeCard(target);
        verify(destination).playCard(owner, target);
        verify(target).activate(game, TriggerType.ON_MOVE);

        // Verifica se a carta alvo é removida da origem e movida para a localização da carta fonte.
    }


    @Test
    void activate_DestinationFull_DoesNothing() {
        when(destination.hasSpace(owner)).thenReturn(false);

        MoveHereEffect effect = new MoveHereEffect();
        effect.activate(game, source, target);

        verify(origin, never()).removeCard(any());
        verify(destination, never()).playCard(any(), any());

        // Verifica se nada acontece quando a localização de destino não tem espaço.
    }

    @Test
    void activate_SameLocation_DoesNothing() {
        when(board.getLocationOf(target)).thenReturn(destination);
        MoveHereEffect effect = new MoveHereEffect();
        effect.activate(game, source, target);

        verify(destination, never()).removeCard(any());
        verify(destination, never()).playCard(any(), any());

        // Verifica se o efeito é ignorado se a carta alvo já estiver na localização do target (origem == igual destino)
    }

}
