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


    private final List<MoveRecord> movesThisRound = new ArrayList<>();
    private final List<MoveRecord> allMoves = new ArrayList<>();

    public void recordMove(Player player, Card card, Location from, Location to, int round) {
        MoveRecord move = new MoveRecord(player, card, from, to, round);
        movesThisRound.add(move);
        allMoves.add(move);
    }

    public void onNewRound() {
        movesThisRound.clear();
    }

    public List<MoveRecord> getMovesThisRound() {
        return List.copyOf(movesThisRound);
    }

    public List<MoveRecord> getAllMoves(){
        return allMoves;
    }
}
