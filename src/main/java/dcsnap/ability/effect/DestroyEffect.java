package dcsnap.ability.effect;

import dcsnap.ability.TriggerType;
import dcsnap.model.*;

public class DestroyEffect implements Effect{

    @Override
    public void activate(Game game, Card card, Target target) {
        if (!(target instanceof Card t)) {
            return;
        }

        t.activate(game, TriggerType.ON_DESTROY);

        if (game.getBoard() == null) {
            return;
        }
        Board board = game.getBoard();
        Location current = board.getLocationOf(card);
        game.getBoard().removeCard(t);

        game.getGameStats().getDestroyStats().recordDestroy(game.getOwnerof(card),card,current,game.getTurnManager().getRoundNumber());
    }
}
