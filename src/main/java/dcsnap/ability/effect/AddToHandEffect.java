package dcsnap.ability.effect;

import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Player;
import dcsnap.model.Target;

public class AddToHandEffect implements Effect{

    private Card add;

    public AddToHandEffect(Card c){
        add = c;
    }

    @Override
    public void activate(Game game, Card card, Target target){
        if (!(target instanceof Player p)) return;
        p.addToHand(add);
    }
}
