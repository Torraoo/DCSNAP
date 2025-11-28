package dcsnap.ability.targeting;

import dcsnap.model.Target;
import dcsnap.model.Game;

public class AlwaysTrueTargetCondition implements TargetCondition{

    @Override
        public boolean matches(Game game, Target source, Target target) {
            return true;
        }


}
