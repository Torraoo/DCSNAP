package dcsnap.ability.effect;

import dcsnap.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

public class GoToOtherSideEffectTest {

    private Game game;
    private Card source;
    private Card targetCard;
    private Player p1;
    private Player p2;
    private Board board;
    private Location location;
    private GoToOtherSideEffect effect;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        source = mock(Card.class);
        targetCard = mock(Card.class);
        board = mock(Board.class);
        location = mock(Location.class);
        effect = new GoToOtherSideEffect();

        p1 = mock(Player.class);
        p2 = mock(Player.class);

        when(game.getPlayer1()).thenReturn(p1);
        when(game.getPlayer2()).thenReturn(p2);
        when(game.getBoard()).thenReturn(board);
        when(board.getLocationOf(targetCard)).thenReturn(location);
        when(location.hasSpace(any())).thenReturn(true);
        when(location.playCard(any(), eq(targetCard))).thenReturn(true);
    }

    @Test
    void activate_MoveFromPlayer1ToPlayer2Success(){
        when(game.getOwnerof(targetCard)).thenReturn(p1);

        effect.activate(game, source, targetCard);

        verify(board).removeCard(targetCard);
        verify(location).playCard(p2, targetCard);

        // Verifica se o alvo (Player1) muda de lado para o Player2.
    }

    @Test
    void activate_MoveFromPlayer2ToPlayer1Success(){
        when(game.getOwnerof(targetCard)).thenReturn(p2);

        effect.activate(game, source, targetCard);

        verify(board).removeCard(targetCard);
        verify(location).playCard(p1, targetCard);

        // Verifica se o alvo (Player2) muda de lado para o Player1.
    }

    @Test
    void activate_NoOwner_DoesNothing(){
        when(game.getOwnerof(targetCard)).thenReturn(null);

        effect.activate(game, source, targetCard);

        verify(board, never()).removeCard(any());
        verify(location, never()).playCard(any(), any());

        // Verifica se nada acontece se a carta alvo não tiver dono.
    }

    @Test
    void activate_LocationFull_RollsBack(){
        when(game.getOwnerof(targetCard)).thenReturn(p1);
        when(location.hasSpace(p2)).thenReturn(false);

        effect.activate(game, source, targetCard);

        verify(board, never()).removeCard(targetCard);
        verify(location, never()).playCard(any(), any());

        // Verifica se a jogada falha e o estado não é alterado se o lado de destino estiver cheio.
    }

    @Test
    void activate_TargetIsNotCard_DoesNothing(){
        Target nonCardTarget = mock(Target.class);
        effect.activate(game, source, nonCardTarget);

        verify(board, never()).removeCard(any());
        verify(location, never()).playCard(any(), any());

        // Verifica se nada acontece se o alvo não for uma Card.
    }

    @Test
    void activate_PlacementFails_RollsBackCard(){
        when(game.getOwnerof(targetCard)).thenReturn(p1);
        Player oldOwner = p1;
        Player newOwner = p2;

        when(location.hasSpace(newOwner)).thenReturn(true);
        when(location.playCard(newOwner, targetCard)).thenReturn(false);

        effect.activate(game, source, targetCard);

        verify(board, times(1)).removeCard(targetCard);
        verify(location, times(1)).playCard(newOwner, targetCard);
        verify(location, times(1)).playCard(oldOwner, targetCard);

        // Verifica se a jogada falha no destino e faz o rollback para o dono original.
    }
}