package dcsnap.stats;

import dcsnap.model.Card;
import dcsnap.model.Location;
import dcsnap.model.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BounceStatsTest {

    private BounceStats bounceStats;
    private Player mockPlayer;
    private Card mockCard;
    private Location mockLocation;

    @BeforeEach
    void setUp() {
        bounceStats = new BounceStats();
        mockPlayer = Mockito.mock(Player.class);
        mockCard = Mockito.mock(Card.class);
        mockLocation = Mockito.mock(Location.class);
    }

    @Test
    void recordBounce_AddsToBothLists() {
        bounceStats.recordBounce(mockPlayer, mockCard, mockLocation, 1);

        List<BounceStats.BounceRecord> currentRound = bounceStats.getBouncesThisRound();
        List<BounceStats.BounceRecord> all = bounceStats.getAllBounces();

        assertEquals(1, currentRound.size());
        assertEquals(1, all.size());

        BounceStats.BounceRecord record = currentRound.get(0);
        assertEquals(mockPlayer, record.player);
        assertEquals(mockCard, record.card);
        assertEquals(mockLocation, record.from);
        assertEquals(1, record.round);

        // Verifica se o registo de bounce é adicionado corretamente às listas da ronda atual e do histórico total.
    }

    @Test
    void onNewRound_ClearsCurrentRoundButKeepsAllTime() {
        bounceStats.recordBounce(mockPlayer, mockCard, mockLocation, 1);

        bounceStats.onNewRound();

        bounceStats.recordBounce(mockPlayer, mockCard, mockLocation, 2);

        List<BounceStats.BounceRecord> currentRound = bounceStats.getBouncesThisRound();
        List<BounceStats.BounceRecord> all = bounceStats.getAllBounces();

        assertEquals(1, currentRound.size());
        assertEquals(2, currentRound.get(0).round);

        assertEquals(2, all.size());
        assertEquals(1, all.get(0).round);
        assertEquals(2, all.get(1).round);

        // Verifica se ao iniciar nova ronda, os registos da ronda atual são limpos mas o histórico total é mantido.
    }

    @Test
    void listsAreImmutable() {
        bounceStats.recordBounce(mockPlayer, mockCard, mockLocation, 1);
        List<BounceStats.BounceRecord> list = bounceStats.getBouncesThisRound();

        assertThrows(UnsupportedOperationException.class, () -> list.clear());

        // Verifica se as listas retornadas são imutáveis para prevenir modificações externas acidentais.
    }

}