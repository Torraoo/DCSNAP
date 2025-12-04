package dcsnap.stats;

import dcsnap.model.Card;
import dcsnap.model.Location;
import dcsnap.model.Player;

import java.util.ArrayList;
import java.util.List;

public final class MovementStats {

    public static final class MoveRecord {
        public final Player player;
        public final Card card;
        public final Location from;
        public final Location to;
        public final int round;

        public MoveRecord(Player p, Card c, Location from, Location to, int round) {
            this.player = p;
            this.card = c;
            this.from = from;
            this.to = to;
            this.round = round;
        }
    }

    // ⬇️ These MUST be inside MovementStats’ braces
    private final List<MoveRecord> movesThisRound = new ArrayList<>();

    public void recordMove(Player player, Card card, Location from, Location to, int round) {
        movesThisRound.add(new MoveRecord(player, card, from, to, round));
    }

    public void onNewRound() {
        movesThisRound.clear();
    }

    public List<MoveRecord> getMovesThisRound() {
        return List.copyOf(movesThisRound);
    }
}
