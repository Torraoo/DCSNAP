package dcsnap.ability.effect;

import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.stats.DestroyStats;
import dcsnap.stats.GameStats;
import dcsnap.stats.MovementStats;
import dcsnap.stats.StatType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.*;

public class PowerFromStatEffectTest {
    private Game game;
    private GameStats gameStats;
    private MovementStats moveStats;
    private DestroyStats destroyStats;
    private Card target;

    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        gameStats = mock(GameStats.class);
        moveStats = mock(MovementStats.class);
        destroyStats = mock(DestroyStats.class);
        target = mock(Card.class);

        when(game.getGameStats()).thenReturn(gameStats);
        when(gameStats.getMovementStats()).thenReturn(moveStats);
        when(gameStats.getDestroyStats()).thenReturn(destroyStats);
    }

    @Test
    void activate_MoveStats_AddsPower(){
        when(moveStats.getAllMoves()).thenReturn(List.of(mock(MovementStats.MoveRecord.class), mock(MovementStats.MoveRecord.class)));
        when(target.getPower()).thenReturn(2);

        PowerFromStatEffect effect = new PowerFromStatEffect(StatType.MOVE, 2);
        effect.activate(game, null, target);

        verify(target).setPower(2 + (2 * 2)); // 2 já tinha, (2*2) adição por serem 2 moves

        // Verifica se o poder é incrementado corretamente com base no número total de moves (neste caso 2 moves).
    }

    @Test
    void applyOngoing_DestroyStats_SetsOngoingPower() {
        when(destroyStats.getAllDestroys()).thenReturn(List.of(mock(DestroyStats.DestroyRecord.class)));
        when(target.getPower()).thenReturn(2);


        PowerFromStatEffect effect = new PowerFromStatEffect(StatType.DESTROY, 3);
        effect.applyOngoing(game, null, target);

        verify(target).setOngoingPower(2*3);

        // Verifica se o poder é incrementado corretamente com base no número total de destruições (neste caso 1 destruição == 3 de poder).
    }

}

