package dcsnap.ability.targeting.condition;

import dcsnap.model.Game;
import dcsnap.model.Target;

public class NotItselfTargetCondition implements TargetCondition {

    @Override
    public boolean matches(Game game, Target source, Target target) {
        return source != target;
    }
}
