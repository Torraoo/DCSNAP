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

public class DestroyStatsTest {

    private DestroyStats stats;
    private Player player;
    private Card card;
    private Location location;

    @BeforeEach
    void setUp() {
        stats = new DestroyStats();
        player = mock(Player.class);
        card = mock(Card.class);
        location = mock(Location.class);
    }

    @Test
    void recordDestroy_AddsToThisRoundAndAll() {
        stats.recordDestroy(player, card, location, 1);

        List<DestroyStats.DestroyRecord> roundStats = stats.getDestroysThisRound();
        List<DestroyStats.DestroyRecord> allStats = stats.getAllDestroys();

        assertEquals(1, roundStats.size());
        assertEquals(1, allStats.size());

        DestroyStats.DestroyRecord record = roundStats.get(0);
        assertEquals(player, record.player);
        assertEquals(card, record.card);
        assertEquals(location, record.at);
        assertEquals(1, record.round);

        // Verifica se o registo é adicionado corretamente às listas da ronda e total.
    }

    @Test
    void onNewRound_ClearsRoundStats_KeepsAllStats() {
        stats.recordDestroy(player, card, location, 1);

        stats.onNewRound();

        assertTrue(stats.getDestroysThisRound().isEmpty());
        assertEquals(1, stats.getAllDestroys().size());

        // Verifica se ao mudar de ronda, a lista da ronda atual é limpa, mas o histórico total é mantido.
    }

    @Test
    void recordMultipleDestroys() {
        stats.recordDestroy(player, card, location, 1);
        stats.recordDestroy(player, card, location, 1);

        assertEquals(2, stats.getDestroysThisRound().size());
        assertEquals(2, stats.getAllDestroys().size());

        // Verifica se múltiplos registos são armazenados corretamente.
    }
}