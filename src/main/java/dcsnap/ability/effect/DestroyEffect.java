package dcsnap.ability.effect;

import dcsnap.model.Card;
import dcsnap.model.Target;
import dcsnap.model.Game;

public class DestroyEffect implements Effect{

    @Override
    public void activate(Game game, Card card, Target target) {
        if (!(target instanceof Card t)) {
            return;
        }

        if (game.getBoard() == null) {
            return;
        }

        game.getBoard().removeCard(t);
    }
}
