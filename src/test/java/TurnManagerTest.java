import dcsnap.Card;
import dcsnap.Game;
import dcsnap.Player;
import dcsnap.TurnManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class TurnManagerTest {

    @Test
    void nextTurnIncrementsRoundAndHandlesEnergyAndReveal() {
        Game game = mock(Game.class);
        Player player1 = mock(Player.class);
        Player player2 = mock(Player.class);
        Card card1 = mock(Card.class);
        Card card2 = mock(Card.class);

        when(game.getPlayer1()).thenReturn(player1);
        when(game.getPlayer2()).thenReturn(player2);

        TurnManager turnManager = new TurnManager(game);

        assertEquals(1, turnManager.getRoundNumber());

        turnManager.cardPlayed(card1);
        turnManager.cardPlayed(card2);

        turnManager.nextTurn();

        verify(card1).activate(game);
        verify(card2).activate(game);

        verify(player1).incrementMaxenergy();
        verify(player2).incrementMaxenergy();
        verify(player1).refillEnergy();
        verify(player2).refillEnergy();

        assertEquals(2, turnManager.getRoundNumber());
    }

    @Test
    void finishPlayingSecondPlayerTriggerNextTurn(){
        Game game = mock(Game.class);
        Player player1 = mock(Player.class);
        Player player2 = mock(Player.class);
        Card card1 = mock(Card.class);
        when(game.getPlayer1()).thenReturn(player1);
        when(game.getPlayer2()).thenReturn(player2);
        TurnManager turnManager = new TurnManager(game);
        turnManager.cardPlayed(card1);
        turnManager.finishPlaying(player1);
        turnManager.finishPlaying(player2);
        assertEquals(2,turnManager.getRoundNumber());
        verify(card1).activate(game);
    }

    @Test
    void finishPlayingFirstPlayerDoesNotAdvanceRound(){
        Game game = mock(Game.class);
        Player player1 = mock(Player.class);
        Player player2 = mock(Player.class);
        Card card1 = mock(Card.class);
        when(game.getPlayer1()).thenReturn(player1);
        when(game.getPlayer2()).thenReturn(player2);
        TurnManager turnManager = new TurnManager(game);
        turnManager.finishPlaying(player1);
        verify(player1,never()).incrementMaxenergy();
        verify(player2,never()).incrementMaxenergy();
        assertEquals(1,turnManager.getRoundNumber());
    }
}
