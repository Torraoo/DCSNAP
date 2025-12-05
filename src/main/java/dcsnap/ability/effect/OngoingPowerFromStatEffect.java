package dcsnap.ability.effect;

import dcsnap.ability.effect.Effect;
import dcsnap.model.*;
import dcsnap.stats.StatType;

public class OngoingPowerFromStatEffect implements Effect{
    private final StatType type;
    private final int amount;

    OngoingPowerFromStatEffect(StatType type,int amount){
        this.type = type;
        this.amount = amount;
    }
    @Override
    public void activate(Game game, Card card, Target target) {



    }
}
