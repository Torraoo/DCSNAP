package dcsnap;

import java.util.ArrayList;
import java.util.List;

public abstract class Ability {
    protected List<Effect> effects;
    private String description;

    Ability(List<Effect> effects,String description){
        this.effects = effects;
        this.description = description;
    }

    Ability(Effect effects,String description){ // constructor used for simple abilities
        this.effects = new ArrayList<>();
        this.effects.add(effects);
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public List<Effect> getEffects() {
        return effects;
    }

    public abstract void activate(Game game, Card card);

}
