package dcsnap.ability.targeting.selector;

import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Player;
import dcsnap.model.Target;

import java.util.ArrayList;
import java.util.List;

public class OpponentHandTargetSelector implements TargetSelector {

    @Override
    public List<Target> selectTargets(Game game, Card source) {

        Player owner = game.getOwnerof(source);
        if (owner == null) return List.of();

        Player opponent = (owner == game.getPlayer1())
                ? game.getPlayer2()
                : game.getPlayer1();

        List<Target> targets = new ArrayList<>();

        for (Card c : opponent.getHand()) {
            targets.add(c); // Card implements Target
        }

        return targets;
    }
}
