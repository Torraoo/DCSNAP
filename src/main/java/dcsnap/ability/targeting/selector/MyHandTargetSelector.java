package dcsnap.ability.targeting.selector;

import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Player;
import dcsnap.model.Target;

import java.util.ArrayList;
import java.util.List;

public class MyHandTargetSelector implements TargetSelector {
    @Override
    public List<Target> selectTargets(Game game, Card source) {
        Player owner = game.getOwnerof(source);
        if (owner == null) return List.of();

        List<Target> targets = new ArrayList<>();

        for (Card c : owner.getHand()) {
            targets.add(c);
        }

        return targets;
    }
}
