package dcsnap.ability.targeting.condition;

import dcsnap.model.Card;
import dcsnap.model.Target;
import dcsnap.ability.ComparisonType;
import dcsnap.model.Game;

public class CompareCostToBaseTargetCondition implements TargetCondition {
   private ComparisonType type;

   public CompareCostToBaseTargetCondition(ComparisonType type){
       this.type = type;
   }



    @Override
    public boolean matches(Game game, Target source, Target target) {
       if (!(target instanceof Card c)) return false;
       int current = c.getCost();
       int base = c.getBaseCost();
        switch (type){
            case LESS:
                return current<base;
            case MORE:
                return current>base;
            case EQUAL:
                return current == base;
            default:
                return false;
        }
    }
}
