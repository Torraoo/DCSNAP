package dcsnap.ability;

import dcsnap.ability.effect.*;
import dcsnap.ability.targeting.*;
import dcsnap.model.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ability {
    private final Effect effect;
    private final TargetCondition targetCondition;
    private final TargetSelector targetSelector;


   public Ability(Effect effect, TargetSelector targetSelector,TargetCondition targetCondition){ // constructor used for simple abilities
        this.effect = effect;
        this.targetSelector = targetSelector;
        this.targetCondition = targetCondition;
    }


    public Effect getEffect() {
        return effect;
    }

    public void activate(Game game, Card card){
    List<Target> targets = targetSelector.selectTargets(game,card);

    for (Target target : targets){
        if (!targetCondition.matches(game,card,target)) continue;
        effect.activate(game,card,target);

    }
    }

    public static final Ability NO_ABILITY =
            new Ability(
                    new ChangeCostEffect(ChangeType.MULTIPLY,1),
                    new SelectSelf(),
                    new AlwaysTrueTargetCondition()
            );

}
