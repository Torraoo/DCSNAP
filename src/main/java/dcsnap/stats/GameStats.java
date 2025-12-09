package dcsnap.stats;

import dcsnap.model.Card;
import dcsnap.model.Location;
import dcsnap.model.Player;

public final class GameStats {

    private final MovementStats movementStats = new MovementStats();
    private final DestroyStats destroyStats = new DestroyStats();


    public MovementStats getMovementStats() {
        return movementStats;
    }

    public DestroyStats getDestroyStats() {
        return destroyStats;
    }

    public void onNewRound() {
        movementStats.onNewRound();
    }

    // called whenever a card actually moves
    public void onCardMoved(Player player, Card card,
                            Location from, Location to, int round) {
        movementStats.recordMove(player, card, from, to, round);
    }

    public void onCardDestroyed(Player player,Card card,Location from, int round){
        destroyStats.recordDestroy(player,card,from,round);
    }
}

