package dcsnap.ability.targeting.filter;

import dcsnap.model.Game;
import dcsnap.model.Target;

import java.util.List;

public class NoFilter implements TargetFilter{
    @Override
    public List<Target> filter(Game game, List<Target> targets) {
        return targets;
    }
}
