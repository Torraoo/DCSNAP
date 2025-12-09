package dcsnap.ability.targeting.selector;

import dcsnap.model.Card;
import dcsnap.model.Target;
import dcsnap.model.Game;

import java.util.ArrayList;
import java.util.List;
import dcsnap.model.Player;

public class MySideTargetSelector implements TargetSelector{

    @Override
    public List<Target> selectTargets(Game game, Card source) {
        Player owner = game.getOwnerof(source);

        if (owner == null) {
            return List.of();
        }

        List<Target> targets = new ArrayList<>();
        for (Card card : game.getBoard().getCards(game.getOwnerof(source))){
         targets.add(card);
        }
        return targets;
    }

}