package dcsnap.model;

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

        when(player1.drawCard()).thenReturn(true);
        when(player2.drawCard()).thenReturn(true);
    }

    // Simula a fase de revelação completa (ativando cards e avançando a roudn).
    @Test
    void nextTurnIncrementsRoundAndHandlesEnergyAndReveal() {
        TurnManager tm = new TurnManager(game);

        assertEquals(1, tm.getRoundNumber());

        tm.cardPlayed(card1);
        tm.cardPlayed(card2);

        tm.finishPlaying(player1);
        tm.finishPlaying(player2);
        // Simula o game loop enquanto chama revealNext() até que a fase termine
        while(tm.isRevealing()) {
            tm.revealNext();
        }

        verify(card1).activate(game);
        verify(card2).activate(game);

        verify(player1).incrementMaxenergy();
        verify(player2).incrementMaxenergy();

        verify(player1).refillEnergy();
        verify(player2).refillEnergy();

        verify(player1).drawCard(); // startTurn() draws a card
        verify(player2).drawCard(); // startTurn() draws a card

        assertEquals(2, tm.getRoundNumber());
    }

    // Simula a fase de revelação para avançar a ronda.
    @Test
    void finishPlayingSecondPlayerTriggerNextTurn() {
        TurnManager tm = new TurnManager(game);

        tm.cardPlayed(card1);

        tm.finishPlaying(player1);
        tm.finishPlaying(player2);

        // Simula o game loop revelando a carta (ativa card1 e depois chama nextTurn)
        while(tm.isRevealing()) {
            tm.revealNext();
        }

        assertEquals(2, tm.getRoundNumber());
        verify(card1).activate(game);
    }

    // Avanço de ronda, verificando que as cartas jogadas são limpas.
    @Test
    void cardsPlayedClearedAfterNextTurn() {
        TurnManager tm = new TurnManager(game);

        tm.cardPlayed(card1);

        // Avança Round 1 (card1 é jogada)
        tm.finishPlaying(player1);
        tm.finishPlaying(player2);
        while(tm.isRevealing()) {
            tm.revealNext();
        }

        verify(card1, times(1)).activate(game);
        assertEquals(2, tm.getRoundNumber());

        // Avança Round 2 (sem cartas jogadas). nextTurn() é chamado diretamente via startRevealPhase.
        tm.finishPlaying(player1);
        tm.finishPlaying(player2);

        // Card1 não deve ser ativada novamente.
        verify(card1, times(1)).activate(game);
        assertEquals(3, tm.getRoundNumber());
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
    void startGameInitializesStateCorrectly() {
        TurnManager tm = new TurnManager(game);

        tm.startGame();

        assertEquals(1, tm.getRoundNumber());
        verify(player1).refillEnergy();
        verify(player2).refillEnergy();
    }
}