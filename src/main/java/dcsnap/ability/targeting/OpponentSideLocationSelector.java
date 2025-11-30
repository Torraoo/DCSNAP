package dcsnap.ability.targeting;

import dcsnap.model.*;

import java.util.ArrayList;
import java.util.List;
import dcsnap.model.Player;

<<<<<<<< HEAD:src/main/java/dcsnap/ability/targeting/OpponentSideLocationSelector.java
public class OpponentSideLocationSelector implements TargetSelector{
========
public class OpponnentSideLocationSelector implements TargetSelector{
>>>>>>>> master:src/main/java/dcsnap/ability/targeting/OpponnentSideLocationSelector.java

    @Override
    public List<Target> selectTargets(Game game, Card source) {
        Board b = game.getBoard();
        List<Location> locations = b.getLocations();
        Player owner = game.getOwnerof(source);
        Player p1 = game.getPlayer1();
        Player p2 = game.getPlayer2();
        Player opponent;

        if (owner == null) {
            return List.of();
        }

        if(owner.equals(p1)){
            opponent =  p2;
        }
        else if(owner.equals(p2)){
            opponent = p1;
        }
        else{
            return List.of();
        }

        for (Location l: locations){
            if(l.contains(source)){
                List<Target> targets = new ArrayList<>();
                for(Card c: l.getCards(opponent)){
                    targets.add(c);
                }
                return targets;
            }
        }
    return List.of();
    }
}
