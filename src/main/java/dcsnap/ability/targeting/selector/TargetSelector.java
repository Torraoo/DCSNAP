package dcsnap.ability.targeting.selector;

import dcsnap.model.Card;
import dcsnap.model.Target;
import dcsnap.model.Game;

import java.util.List;

public interface TargetSelector {
    public List<Target> selectTargets(Game game, Card source);
}
