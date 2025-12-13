package dcsnap.ability.effect;

import dcsnap.ability.TriggerType;
import dcsnap.model.*;

public class MoveHereEffect implements Effect {

    @Override
    public void activate(Game game, Card sourceCard, Target target) {
        if (!(target instanceof Card targetCard)) return;

        Board board = game.getBoard();

        Location destination = board.getLocationOf(sourceCard);
        if (destination == null) return;

        Location from = board.getLocationOf(targetCard);
        if (from == null) return;

        if (from == destination) return;

        Player owner = game.getOwnerof(targetCard);
        if (owner == null) return;

        if (!destination.hasSpace(owner)) return;

        from.removeCard(targetCard);
        destination.playCard(owner, targetCard);

        targetCard.activate(game, TriggerType.ON_MOVE);

        game.getGameStats().onCardMoved(
                owner,
                targetCard,
                from,
                destination,
                game.getTurnManager().getRoundNumber()
        );
    }
}
