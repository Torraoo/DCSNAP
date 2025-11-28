package dcsnap.ability.effect;

import dcsnap.Card;
import dcsnap.Target;
import dcsnap.model.Game;

public interface Effect {
    public abstract void activate(Game game, Card card, Target target);
}
