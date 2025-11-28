package dcsnap;

import dcsnap.model.Game;

public interface TargetCondition {
    boolean matches(Game game, Target source, Target target);
}
