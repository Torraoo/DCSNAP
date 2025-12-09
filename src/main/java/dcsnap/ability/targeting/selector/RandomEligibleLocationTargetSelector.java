package dcsnap.ability.targeting.selector;

import dcsnap.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomEligibleLocationTargetSelector implements TargetSelector {

    private final Random rng = new Random();

    @Override
    public List<Target> selectTargets(Game game, Card source) {

        Player owner = game.getOwnerof(source);
        if (owner == null) return List.of();

        List<Location> eligible = new ArrayList<>();

        for (Location loc : game.getBoard().getLocations()) {
            if (loc.hasSpace(owner) && loc != game.getBoard().getLocationOf(source)) {
                eligible.add(loc);
            }
        }

        if (eligible.isEmpty()) return List.of();

        Location chosen = eligible.get(rng.nextInt(eligible.size()));
        return List.of(chosen);
    }
}
