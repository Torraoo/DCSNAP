package dcsnap.ability.targeting.selector;

import dcsnap.model.Card;
import dcsnap.model.Target;
import dcsnap.model.*;

import java.util.ArrayList;
import java.util.List;

public class OpponentSideTargetSelector implements TargetSelector{

    @Override
    public List<Target> selectTargets(Game game, Card source) {
        Player owner = game.getOwnerof(source);
        Player p1 = game.getPlayer1();
        Player p2 = game.getPlayer2();

        if(owner == null) return List.of();
        Player opponent;
        if(owner.equals(p1)){
            opponent = p2;
        }
        else if(owner.equals(p2)){
            opponent = p1;
        }
        else return List.of();

        List<Target> targets = new ArrayList<>();
        for(Card c: game.getBoard().getCards(opponent)){
            targets.add(c);
        }
        return targets;
    }
}
