package dcsnap.ability.targeting.condition;

import dcsnap.ability.ComparisonType;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;

public class CompareCostTargetCondition implements TargetCondition{
    int amount;
    ComparisonType type;

    public CompareCostTargetCondition(ComparisonType type,int amount){
        this.type = type;
        this.amount = amount;
    }


    @Override
    public boolean matches(Game game, Target source, Target target) {
        if (!(target instanceof Card c)) return false;
        int cost = c.getCost();
        return switch (type) {
            case LESS  -> cost < amount;
            case MORE  -> cost > amount;
            case EQUAL -> cost == amount;
        };
    }
}
