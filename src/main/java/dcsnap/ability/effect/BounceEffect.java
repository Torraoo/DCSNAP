package dcsnap.ability.effect;

import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Player;
import dcsnap.model.Target;

public class BounceEffect implements Effect {
    @Override
    public void activate(Game game, Card card, Target target) {
        if(!(target instanceof Card t)) return;

        Player owner = game.getOwnerof(t);
        if (owner == null) return;

        if(owner.addToHand(t)){
            game.getBoard().removeCard(t);
            game.getGameStats().onCardBounced(game.getOwnerof(t),t,game.getBoard().getLocationOf(t),game.getTurnManager().getRoundNumber());
        }

    }
}

