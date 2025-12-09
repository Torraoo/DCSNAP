package dcsnap.ability.targeting.selector;

import dcsnap.model.Card;
import dcsnap.model.Target;
import dcsnap.model.Game;

import java.util.ArrayList;
import java.util.List;

public class AllCardsTargetSelector implements TargetSelector{
    @Override
    public List<Target> selectTargets(Game game, Card source) {
            List<Target> targets = new ArrayList<>();

            for (Card c : game.getBoard().getAllCards()) {
                targets.add(c);
            }

            return targets;
    }
}
