package dcsnap.ability.targeting;
import dcsnap.model.*;
import dcsnap.Card;
import dcsnap.Target;

import java.util.List;

public class MyPlayerTargetSelector implements TargetSelector{

    @Override
    public List<Target> selectTargets(Game game, Card source) {
        Player owner = game.getOwnerof(source);
        if (owner != null){
            return List.of(owner);
        }
        return List.of();
    }
}
