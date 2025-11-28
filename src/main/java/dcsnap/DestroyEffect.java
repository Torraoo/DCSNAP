package dcsnap;

import dcsnap.model.Game;

public class DestroyEffect implements Effect{

    @Override
    public void activate(Game game, Card card, Target target) {
        if (!(target instanceof Card t)) {
            return;
        }
        game.getBoard().removeCard(t);
    }
}
