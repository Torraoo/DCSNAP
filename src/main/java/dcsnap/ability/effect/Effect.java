package dcsnap.ability.effect;

import dcsnap.model.Card;
import dcsnap.model.Target;
import dcsnap.model.Game;

public interface Effect {
    public abstract void activate(Game game, Card card, Target target);
}
