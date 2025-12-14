package dcsnap.model;

import dcsnap.stats.GameStats;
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
    GameStats gameStats;

    @BeforeEach
    void setup() {
        game = mock(Game.class);
        player1 = mock(Player.class);
        player2 = mock(Player.class);
        card1 = mock(Card.class);
        card2 = mock(Card.class);
        gameStats = mock(GameStats.class);

        when(game.getPlayer1()).thenReturn(player1);
        when(game.getPlayer2()).thenReturn(player2);
        when(game.getGameStats()).thenReturn(gameStats);

        when(player1.drawCard()).thenReturn(true);
        when(player2.drawCard()).thenReturn(true);
    }

    @Test
    void nextTurnIncrementsRoundAndHandlesEnergyAndReveal() {
        TurnManager tm = new TurnManager(game);

        assertEquals(1, tm.getRoundNumber());

        tm.cardPlayed(card1);
        tm.cardPlayed(card2);

        tm.finishPlaying(player1);
        tm.finishPlaying(player2);

        while(tm.isRevealing()) {
            tm.revealNext();
        }

        verify(card1).activate(game);
        verify(card2).activate(game);

        verify(player1).incrementMaxenergy();
        verify(player2).incrementMaxenergy();

        verify(player1).refillEnergy();
        verify(player2).refillEnergy();

        verify(gameStats).onNewRound();

        assertEquals(2, tm.getRoundNumber());

        // Simula uma fase de jogo completa e verifica incremento de ronda, energia e chamadas de stats.
    }

    @Test
    void finishPlayingSecondPlayerTriggerNextTurn() {
        TurnManager tm = new TurnManager(game);

        tm.cardPlayed(card1);

        tm.finishPlaying(player1);
        tm.finishPlaying(player2);

        while(tm.isRevealing()) {
            tm.revealNext();
        }

        assertEquals(2, tm.getRoundNumber());
        verify(card1).activate(game);

        // Verifica se o jogo avança para a próxima ronda após o segundo jogador terminar.
    }

    @Test
    void cardsPlayedClearedAfterNextTurn() {
        TurnManager tm = new TurnManager(game);

        tm.cardPlayed(card1);

        // Round 1
        tm.finishPlaying(player1);
        tm.finishPlaying(player2);
        while(tm.isRevealing()) {
            tm.revealNext();
        }

        verify(card1, times(1)).activate(game);
        assertEquals(2, tm.getRoundNumber());

        // Round 2
        tm.finishPlaying(player1);
        tm.finishPlaying(player2);

        verify(card1, times(1)).activate(game);
        assertEquals(3, tm.getRoundNumber());

        // Garante que as cartas jogadas na ronda anterior não são reativadas na nova ronda.
    }

    @Test
    void finishPlayingFirstPlayerDoesNotAdvanceRound() {
        TurnManager tm = new TurnManager(game);

        tm.finishPlaying(player1);

        verify(player1, never()).incrementMaxenergy();
        verify(player2, never()).incrementMaxenergy();
        assertEquals(1, tm.getRoundNumber());

        // Verifica se a ronda não avança se apenas o primeiro jogador terminar o turno.
    }

    @Test
    void finishPlayingWrongPlayerDoesNothing() {
        TurnManager tm = new TurnManager(game);
        Player random = mock(Player.class);

        tm.finishPlaying(random);

        assertEquals(1, tm.getRoundNumber());
        verify(player1, never()).incrementMaxenergy();
        verify(player2, never()).incrementMaxenergy();

        // Verifica se nada acontece se um jogador inválido tentar terminar o turno.
    }

    @Test
    void startGameInitializesStateCorrectly() {
        TurnManager tm = new TurnManager(game);

        tm.startGame();

        assertEquals(1, tm.getRoundNumber());
        verify(player1).refillEnergy();
        verify(player2).refillEnergy();

        // Verifica se o estado inicial do jogo é configurado corretamente.
    }


    @Test
    void testNextTurnIncrementsRoundOnly() {
        TurnManager tm = new TurnManager(game);
        tm.startGame();
        assertEquals(1, tm.getRoundNumber());

        tm.nextTurn();
        assertEquals(2, tm.getRoundNumber());

        tm.nextTurn();
        assertEquals(3, tm.getRoundNumber());

        // Verifica se a ronda é incrementada sequencialmente a cada chamada de nextTurn.
    }
}