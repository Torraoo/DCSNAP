package dcsnap.ability.effect;

import dcsnap.model.*;
import dcsnap.model.Location;
import dcsnap.ability.effect.Effect;

public class GoToOtherSideEffect implements Effect {

    @Override
    public void activate(Game game, Card card, Target target) {

        if (!(target instanceof Card targetCard)) return;

        Player oldOwner = game.getOwnerof(targetCard);
        if (oldOwner == null) return;

        Player newOwner = (oldOwner == game.getPlayer1())
                ? game.getPlayer2()
                : game.getPlayer1();

        Location originalLocation = game.getBoard().getLocationOf(targetCard);
        if(originalLocation.playCard(newOwner, targetCard)){
            game.getBoard().removeCard(targetCard);
        }







    }
}
