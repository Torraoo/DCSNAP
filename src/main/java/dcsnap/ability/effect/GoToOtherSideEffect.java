package dcsnap.ability.effect;

import dcsnap.model.*;

public class GoToOtherSideEffect implements Effect {

    @Override
    public void activate(Game game, Card card, Target target) {

        if (!(target instanceof Card targetCard)) return;

        Player oldOwner = game.getOwnerof(targetCard);
        if (oldOwner == null) return;

        Player newOwner = (oldOwner == game.getPlayer1())
                ? game.getPlayer2()
                : game.getPlayer1();

        Board board = game.getBoard();
        Location originalLocation = board.getLocationOf(targetCard);

        if (originalLocation == null) return;

        if (!originalLocation.hasSpace(newOwner)) return;

        board.removeCard(targetCard);

        boolean placed = originalLocation.playCard(newOwner, targetCard);

        if (!placed) {
            originalLocation.playCard(oldOwner, targetCard);
        }
    }
}
