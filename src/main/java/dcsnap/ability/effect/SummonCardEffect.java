package dcsnap.ability.effect;

import dcsnap.model.*;

public class SummonCardEffect implements Effect {

    private final Card summon;
    private final boolean otherSide;

    public SummonCardEffect(Card summon) {
        this.summon = summon;
        this.otherSide = false;
    }

    public SummonCardEffect(Card summon, boolean otherSide) {
        this.summon = summon;
        this.otherSide = otherSide;
    }

    @Override
    public void activate(Game game, Card card, Target target) {
        if (!(target instanceof Location l)) return;

        Player owner = game.getOwnerof(card);
        if (owner == null) return;

        Player p = otherSide
                ? (owner == game.getPlayer1() ? game.getPlayer2() : game.getPlayer1())
                : owner;

        summon.setRevealed(true);
        l.playCard(p, summon);
    }
}

