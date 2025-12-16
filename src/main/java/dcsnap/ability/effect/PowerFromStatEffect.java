package dcsnap.ability.effect;

import dcsnap.model.*;
import dcsnap.stats.StatType;

public class PowerFromStatEffect implements Effect {

    private final StatType type;
    private final int amount;

    public PowerFromStatEffect(StatType type, int amount) {
        this.type = type;
        this.amount = amount;
    }

    @Override
    public void activate(Game game, Card card, Target target) {
        if (!(target instanceof Card t)) return;

        int count = switch (type) {
            case MOVE -> game.getGameStats().getMovementStats().getAllMoves().size();
            case DESTROY -> game.getGameStats().getDestroyStats().getAllDestroys().size();
            case BOUNCE -> game.getGameStats().getBounceStats().getAllBounces().size();
        };

        t.setPower(t.getPower() + amount * count);
    }

    @Override
    public void applyOngoing(Game game, Card card, Target target) {
        if (!(target instanceof Card t)) return;

        int count = switch (type) {
            case MOVE -> game.getGameStats().getMovementStats().getAllMoves().size();
            case DESTROY -> game.getGameStats().getDestroyStats().getAllDestroys().size();
            case BOUNCE -> game.getGameStats().getBounceStats().getAllBounces().size();
        };

        t.setOngoingPower(amount * count);
    }
}
