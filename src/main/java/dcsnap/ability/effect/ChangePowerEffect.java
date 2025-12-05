package dcsnap.ability.effect;

import dcsnap.model.Card;
import dcsnap.model.Target;
import dcsnap.ability.ChangeType;
import dcsnap.model.Game;

public class ChangePowerEffect implements Effect {
    private final ChangeType type;
    private final int amount;
    public ChangePowerEffect(ChangeType type, int ammount){
        this.type = type;
        this.amount = ammount;
    }

    @Override
    public void activate(Game game, Card card, Target target) {

        if (!(target instanceof Card t)) {
            return;
        }

        if (type == ChangeType.SET){
            t.setPower(amount);
        } else if (type == ChangeType.ADD){
            t.setPower(t.getPower()+amount);
        }else {
            t.setPower(t.getPower()*amount);
        }
    }

    @Override
    public void applyOngoing(Game game, Card source, Target target) {
        if (!(target instanceof Card c)) return;

        if (type != ChangeType.ADD) return;

        c.setOngoingPower(c.getOngoingPower()+amount);
    }
}


