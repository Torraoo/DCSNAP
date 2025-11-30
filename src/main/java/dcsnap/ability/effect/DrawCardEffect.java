package dcsnap.ability.effect;
import dcsnap.model.Player;
import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;

public class DrawCardEffect implements Effect{

    @Override
    public void activate(Game game, Card card, Target target) {
        if (!(target instanceof Player p)) return;

        p.drawCard();
    }
}
