package dcsnap.stats;

import dcsnap.model.Card;
import dcsnap.model.Location;
import dcsnap.model.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

public class MovementStatsTest {

    private MovementStats stats;
    private Player player;
    private Card card;
    private Location from;
    private Location to;

    @BeforeEach
    void setUp() {
        stats = new MovementStats();
        player = mock(Player.class);
        card = mock(Card.class);
        from = mock(Location.class);
        to = mock(Location.class);
    }

    @Test
    void recordMove_AddsToThisRoundAndAll() {
        stats.recordMove(player, card, from, to, 1);

        List<MovementStats.MoveRecord> roundStats = stats.getMovesThisRound();
        List<MovementStats.MoveRecord> allStats = stats.getAllMoves();

        assertEquals(1, roundStats.size());
        assertEquals(1, allStats.size());

        MovementStats.MoveRecord record = roundStats.get(0);
        assertEquals(player, record.player);
        assertEquals(card, record.card);
        assertEquals(from, record.from);
        assertEquals(to, record.to);
        assertEquals(1, record.round);

        // Verifica se o movimento é registado corretamente com origem, destino e ronda.
    }

    @Test
    void onNewRound_ClearsRoundStats_KeepsAllStats() {
        stats.recordMove(player, card, from, to, 1);

        stats.onNewRound();

        assertTrue(stats.getMovesThisRound().isEmpty());
        assertEquals(1, stats.getAllMoves().size());

        // Verifica se ao mudar de ronda, os movimentos da ronda atual são limpos, mas o histórico total persiste.
    }

    @Test
    void recordMultipleMoves() {
        stats.recordMove(player, card, from, to, 1);
        stats.recordMove(player, card, to, from, 2);

        assertEquals(2, stats.getMovesThisRound().size());
        assertEquals(2, stats.getAllMoves().size());

        // Verifica se múltiplos movimentos são registados corretamente na mesma lista.
    }
}