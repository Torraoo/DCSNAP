package dcsnap.ability.targeting.condition;

import dcsnap.model.Target;
import dcsnap.model.Game;

public interface TargetCondition {
    boolean matches(Game game, Target source, Target target);
}
