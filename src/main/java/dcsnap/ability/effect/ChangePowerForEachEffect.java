package dcsnap.ability.effect;

import dcsnap.ability.ChangeType;
import dcsnap.ability.targeting.TargetSelector;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;

import java.util.List;

public class ChangePowerForEachEffect implements Effect {
    private final ChangeType type;
    private final int amount;
    public ChangePowerForEachEffect(ChangeType type, int ammount){
        this.type = type;
        this.amount = ammount;
    }


    @Override
    public void activate(Game game, Card card, Target target) {
        if (type == ChangeType.SET){
            card.setPower(amount);
        } else if (type == ChangeType.ADD){
            card.setPower(card.getPower()+amount);
        }else {
            card.setPower(card.getPower()*amount);
        }
    }
}
