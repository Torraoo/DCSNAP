package dcsnap;

import java.util.ArrayList;
import java.util.List;

public class Ability {
    private final List<Effect> effects;
    private final String description;
    private final TargetSelector targetSelector;


    Ability(List<Effect> effects, String description, TargetSelector targetSelector){
        this.effects = effects;
        this.description = description;
        this.targetSelector = targetSelector;
    }

    Ability(Effect effects, String description, TargetSelector targetSelector){ // constructor used for simple abilities
        this.effects = new ArrayList<>();
        this.effects.add(effects);
        this.description = description;
        this.targetSelector = targetSelector;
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
        for (Effect e : effects){
            e.activate(game,card,target);
        }
    }
    }

}
