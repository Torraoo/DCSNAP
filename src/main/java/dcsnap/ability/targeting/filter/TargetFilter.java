package dcsnap.ability.targeting.filter;

import dcsnap.model.Game;
import dcsnap.model.Target;

import java.util.List;

public interface TargetFilter {
    List<Target> filter(Game game, List<Target> targets);
}
