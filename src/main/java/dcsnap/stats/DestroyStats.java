package dcsnap.stats;

import dcsnap.model.Card;
import dcsnap.model.Location;
import dcsnap.model.Player;

import java.util.ArrayList;
import java.util.List;

public final class DestroyStats {

    public static final class DestroyRecord {
        public final Player player;
        public final Card card;
        public final Location at;
        public final int round;

        public DestroyRecord(Player p, Card c, Location at, int round) {
            this.player = p;
            this.card = c;
            this.at = at;
            this.round = round;
        }
    }

    private final List<DestroyRecord> destroysThisRound = new ArrayList<>();
    private final List<DestroyRecord> allDestroys = new ArrayList<>();

    public void recordDestroy(Player player, Card card, Location at, int round) {
        DestroyRecord d = new DestroyRecord(player, card, at, round);
        destroysThisRound.add(d);
        allDestroys.add(d);
    }

    public void onNewRound() {
        destroysThisRound.clear();
    }

    public List<DestroyRecord> getDestroysThisRound() {
        return List.copyOf(destroysThisRound);
    }

    public List<DestroyRecord> getAllDestroys() {
        return List.copyOf(allDestroys);
    }
}
