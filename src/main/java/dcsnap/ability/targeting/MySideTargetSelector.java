package dcsnap.ability.targeting;

import dcsnap.model.Card;
import dcsnap.model.Target;
import dcsnap.model.Game;

import java.util.ArrayList;
import java.util.List;

public class MySideTargetSelector implements TargetSelector{

    @Override
    public List<Target> selectTargets(Game game, Card source) {
        List<Target> targets = new ArrayList<>();
        for (Card card : game.getBoard().getCards(game.getOwnerof(source))){
         targets.add(card);
        }
        return targets;
    }
}
