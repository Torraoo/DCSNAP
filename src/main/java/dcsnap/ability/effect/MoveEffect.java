package dcsnap.ability.effect;
import dcsnap.ability.TriggerType;
import dcsnap.model.*;

public class MoveEffect implements Effect{

    @Override
    public void activate(Game game, Card card, Target target) {
            if (!(target instanceof Location destination)) return;

            Player owner = game.getOwnerof(card);
            if (owner == null) return;
            if (!destination.hasSpace(owner)) return;

            Board board = game.getBoard();
            Location current = board.getLocationOf(card);
            if (current != null) current.removeCard(card);

            destination.playCard(owner, card);
            card.activate(game, TriggerType.ON_MOVE);

            game.getGameStats().getMovementStats().recordMove(game.getOwnerof(card),card,current,destination,game.getTurnManager().getRoundNumber());

    }
}
