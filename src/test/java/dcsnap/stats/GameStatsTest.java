package dcsnap.stats;

import dcsnap.model.Card;
import dcsnap.model.Location;
import dcsnap.model.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

public class GameStatsTest {

    @Test
    void stats_RecordAndRetrieveMoves() {
        GameStats stats = new GameStats();
        stats.onCardMoved(mock(Player.class), mock(Card.class), mock(Location.class), mock(Location.class), 1);

        assertEquals(1, stats.getMovementStats().getMovesThisRound().size());
        assertEquals(1, stats.getMovementStats().getAllMoves().size());

        // Verifica se um movimento é registado corretamente nas listas da ronda e total.
    }

    @Test
    void onNewRound_ClearsRoundStatsButKeepsTotal() {
        GameStats stats = new GameStats();
        stats.onCardMoved(mock(Player.class), mock(Card.class), mock(Location.class), mock(Location.class), 1);

        stats.onNewRound();

        assertTrue(stats.getMovementStats().getMovesThisRound().isEmpty());
        assertEquals(1, stats.getMovementStats().getAllMoves().size());

        // Verifica se ao iniciar nova ronda, os stats da ronda atual são limpos mas o histórico total é mantido.
    }
}