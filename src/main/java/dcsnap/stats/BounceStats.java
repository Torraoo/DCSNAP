package dcsnap.stats;

import dcsnap.model.Card;
import dcsnap.model.Location;
import dcsnap.model.Player;

import java.util.ArrayList;
import java.util.List;

public final class BounceStats {

    public static final class BounceRecord {
        public final Player player;
        public final Card card;
        public final Location from;
        public final int round;

        public BounceRecord(Player player, Card card, Location from, int round) {
            this.player = player;
            this.card = card;
            this.from = from;
            this.round = round;
        }
    }

    private final List<BounceRecord> bouncesThisRound = new ArrayList<>();
    private final List<BounceRecord> allBounces = new ArrayList<>();

    public void recordBounce(Player player, Card card, Location from, int round) {
        BounceRecord r = new BounceRecord(player, card, from, round);
        bouncesThisRound.add(r);
        allBounces.add(r);
    }

    public void onNewRound() {
        bouncesThisRound.clear();
    }

    public List<BounceRecord> getBouncesThisRound() {
        return List.copyOf(bouncesThisRound);
    }

    public List<BounceRecord> getAllBounces() {
        return List.copyOf(allBounces);
    }
}
