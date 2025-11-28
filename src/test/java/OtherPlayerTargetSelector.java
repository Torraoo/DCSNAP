import dcsnap.*;
import dcsnap.model.*;
import dcsnap.ability.targeting.TargetSelector;

import java.util.List;

public class OtherPlayerTargetSelector implements TargetSelector {

    @Override
    public List<Target> selectTargets(Game game, Card source) {

        Player owner = game.getOwnerof(source);
        Player p1 = game.getPlayer1();
        Player p2 = game.getPlayer2();

        if (owner == null) return List.of();

        if(owner.equals(p1)){
            return List.of(p2);
        }
        else if (owner.equals(p2)){
            return List.of(p1);
        }

        return List.of();
    }
}
