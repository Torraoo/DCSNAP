package dcsnap.ability.effect;

import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Location;
import dcsnap.model.Target;

public class SummonCardEffect implements Effect{

    private Card summon;

    public SummonCardEffect(Card card){
        this.summon = card;
    }

    @Override
    public void activate(Game game, Card card, Target target) {
        if (!(target instanceof Location l)) return;
        summon.setRevealed(true);
        l.playCard(game.getOwnerof(card),summon);


    }
}
