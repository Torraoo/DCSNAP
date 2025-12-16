package dcsnap.stats;

import dcsnap.model.Card;
import dcsnap.model.Location;
import dcsnap.model.Player;

public final class GameStats {

    private final MovementStats movementStats = new MovementStats();
    private final DestroyStats destroyStats = new DestroyStats();
    private final BounceStats bounceStats = new BounceStats();

    public MovementStats getMovementStats() {
        return movementStats;
    }

    public DestroyStats getDestroyStats() {
        return destroyStats;
    }

    public BounceStats getBounceStats() {
        return bounceStats;
    }

    public void onNewRound() {
        movementStats.onNewRound();
        destroyStats.onNewRound();
        bounceStats.onNewRound();
    }

    public void onCardMoved(Player player, Card card,
                            Location from, Location to, int round) {
        movementStats.recordMove(player, card, from, to, round);
    }

    public void onCardDestroyed(Player player, Card card,
                                Location from, int round) {
        destroyStats.recordDestroy(player, card, from, round);
    }

    public void onCardBounced(Player player, Card card,
                              Location from, int round) {
        bounceStats.recordBounce(player, card, from, round);
    }
}
