package dcsnap;

import java.util.List;

public class ApplyToItselfAbility extends Ability{

    ApplyToItselfAbility(List<Effect> effects,String description){
        super(effects,description);
    }

    ApplyToItselfAbility(Effect effects,String description){
        super(effects,description);
    }

    @Override
    public void activate(Game game, Card card){
        for(Effect effect : effects){
            effect.activate(card);
        }
    }
}
