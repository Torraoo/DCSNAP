import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Player;
import dcsnap.model.TurnManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TurnManagerTest {

    Game game;
    Player player1;
    Player player2;
    Card card1;
    Card card2;

    @BeforeEach
    void setup() {
        game = mock(Game.class);
        player1 = mock(Player.class);
        player2 = mock(Player.class);
        card1 = mock(Card.class);
        card2 = mock(Card.class);

        when(game.getPlayer1()).thenReturn(player1);
        when(game.getPlayer2()).thenReturn(player2);
    }

    @Test
    void nextTurnIncrementsRoundAndHandlesEnergyAndReveal() {
        TurnManager tm = new TurnManager(game);

        assertEquals(1, tm.getRoundNumber());

        tm.cardPlayed(card1);
        tm.cardPlayed(card2);

        tm.nextTurn();

        verify(card1).activate(game);
        verify(card2).activate(game);

        verify(player1).incrementMaxenergy();
        verify(player2).incrementMaxenergy();

        verify(player1).refillEnergy();
        verify(player2).refillEnergy();

        assertEquals(2, tm.getRoundNumber());
    }

    @Test
    void finishPlayingSecondPlayerTriggerNextTurn() {
        TurnManager tm = new TurnManager(game);

        tm.cardPlayed(card1);

        tm.finishPlaying(player1);
        tm.finishPlaying(player2);

        assertEquals(2, tm.getRoundNumber());
        verify(card1).activate(game);
    }

    @Test
    void finishPlayingFirstPlayerDoesNotAdvanceRound() {
        TurnManager tm = new TurnManager(game);

        tm.finishPlaying(player1);

        verify(player1, never()).incrementMaxenergy();
        verify(player2, never()).incrementMaxenergy();
        assertEquals(1, tm.getRoundNumber());
    }

    @Test
    void finishPlayingWrongPlayerDoesNothing() {
        TurnManager tm = new TurnManager(game);
        Player random = mock(Player.class);

        tm.finishPlaying(random);

        assertEquals(1, tm.getRoundNumber());
        verify(player1, never()).incrementMaxenergy();
        verify(player2, never()).incrementMaxenergy();
    }

    @Test
    void cardsPlayedClearedAfterNextTurn() {
        TurnManager tm = new TurnManager(game);

        tm.cardPlayed(card1);
        tm.nextTurn();

        verify(card1, times(1)).activate(game);

        tm.nextTurn();

        verify(card1, times(1)).activate(game);
    }

    @Test
    void startGameInitializesStateCorrectly() {
        TurnManager tm = new TurnManager(game);

        tm.startGame();

        assertEquals(1, tm.getRoundNumber());
        verify(player1).refillEnergy();
        verify(player2).refillEnergy();
    }
}
