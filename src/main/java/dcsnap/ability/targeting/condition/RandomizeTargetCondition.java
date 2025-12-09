package dcsnap.ability.targeting.condition;

import dcsnap.model.Target;
import dcsnap.model.*;

import java.util.Random;

public class RandomizeTargetCondition implements TargetCondition {
    private final int percentage;
    private final Random random;

    public RandomizeTargetCondition(int percentage){
        if (percentage < 0 || percentage > 100){
            throw new IllegalArgumentException();
        }
        this.percentage = percentage;
        this.random = new Random();
    }

    @Override
    public boolean matches(Game game, Target source, Target target){
        return random.nextInt(100) < percentage;
    }
}
