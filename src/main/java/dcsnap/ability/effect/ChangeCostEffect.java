package dcsnap.ability.effect;

import dcsnap.model.Card;
import dcsnap.model.Target;
import dcsnap.ability.ChangeType;
import dcsnap.model.Game;

public class ChangeCostEffect implements Effect {
    private final ChangeType type;
    private final int amount;
    public ChangeCostEffect(ChangeType type, int ammount){
        this.type = type;
        this.amount = ammount;
    }

    @Override
    public void activate(Game game, Card card, Target target) {
        int newCost;

        if (!(target instanceof Card t)) {
            return;
        }

        if (type == ChangeType.SET) {
            newCost = amount;
        } else if (type == ChangeType.ADD) {
            newCost = t.getCost() + amount;
        } else {
            newCost = t.getCost() * amount;
        }

        newCost = Math.max(0, Math.min(6, newCost));

        t.setCost(newCost);
    }
}

