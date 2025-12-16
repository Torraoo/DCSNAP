package dcsnap.ability.targeting.selector;

import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;

import java.util.List;

public class ThisLocationTargetSelector implements TargetSelector{
    @Override
    public List<Target> selectTargets(Game game, Card source) {
        return List.of(game.getBoard().getLocationOf(source));
    }
}
