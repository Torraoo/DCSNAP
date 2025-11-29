package dcsnap.ability.effect;

import dcsnap.ability.ChangeType;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Player;
import dcsnap.model.Target;

public class ChangePlayerMaxEnergyEffect implements Effect {
    private ChangeType type;
    private int amount;

    public ChangePlayerMaxEnergyEffect(ChangeType type, int amount){
        this.type = type;
        this.amount = amount;
    }

    @Override
    public void activate(Game game, Card card, Target target) {
        if (!(target instanceof Player p)) return;

        switch (type) {
            case ADD -> p.setMaxenergy(p.getMaxenergy()+amount);
            case MULTIPLY -> p.setMaxenergy(p.getMaxenergy()*amount);
            case SET -> p.setMaxenergy(amount);
        }
    }
}

