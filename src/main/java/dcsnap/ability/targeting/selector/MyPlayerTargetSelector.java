package dcsnap.ability.targeting.selector;
import dcsnap.model.*;
import dcsnap.model.Card;
import dcsnap.model.Target;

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
