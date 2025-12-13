package dcsnap.ability.targeting.condition;


import dcsnap.ability.ComparisonType;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;

public class ComparePowerTargetCondition implements TargetCondition {
    int amount;
    ComparisonType type;

    public ComparePowerTargetCondition(ComparisonType type,int amount){
        this.type = type;
        this.amount = amount;
    }


    @Override
    public boolean matches(Game game, Target source, Target target) {
        if (!(target instanceof Card c)) return false;
        int power = c.getPower();
        return switch (type) {
            case LESS  -> power < amount;
            case MORE  -> power > amount;
            case EQUAL -> power == amount;
        };
    }
}
