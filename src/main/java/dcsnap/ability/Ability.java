package dcsnap.ability;

import dcsnap.model.Card;
import dcsnap.model.Target;
import dcsnap.ability.effect.Effect;
import dcsnap.ability.targeting.TargetCondition;
import dcsnap.ability.targeting.TargetSelector;
import dcsnap.model.Game;

import java.util.ArrayList;
import java.util.List;

public class Ability {
    private final List<Effect> effects;
    private final String description;
    private final TargetCondition targetCondition;
    private final TargetSelector targetSelector;


   public Ability(List<Effect> effects, String description, TargetSelector targetSelector, TargetCondition targetCondition){
        this.effects = effects;
        this.description = description;
        this.targetSelector = targetSelector;
        this.targetCondition = targetCondition;
    }

   public Ability(Effect effects, String description, TargetSelector targetSelector,TargetCondition targetCondition){ // constructor used for simple abilities
        this.effects = new ArrayList<>();
        this.effects.add(effects);
        this.description = description;
        this.targetSelector = targetSelector;
        this.targetCondition = targetCondition;
    }

    public String getDescription() {
        return description;
    }

    public List<Effect> getEffects() {
        return effects;
    }

    public void activate(Game game, Card card){
    List<Target> targets = targetSelector.selectTargets(game,card);

    for (Target target : targets){
        if (!targetCondition.matches(game,card,target)) continue;
        for (Effect e : effects){
            e.activate(game,card,target);
        }
    }
    }

}
