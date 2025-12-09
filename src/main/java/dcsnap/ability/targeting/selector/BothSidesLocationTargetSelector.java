package dcsnap.ability.targeting.selector;

import dcsnap.model.Card;
import dcsnap.model.Target;
import dcsnap.model.Board;
import dcsnap.model.Game;
import dcsnap.model.Location;

import java.util.ArrayList;
import java.util.List;

public class BothSidesLocationTargetSelector implements TargetSelector {
    @Override
    public List<Target> selectTargets(Game game, Card source) {

        Board b = game.getBoard();
        List<Location> locations = b.getLocations();

        for (Location l : locations) {
            if (l.contains(source)) {
                List<Target> targets = new ArrayList<>();
                for (Card c : l.getAllCards()) {
                    targets.add(c);
                }
                return targets;
            }
        }
        return List.of();
    }
}
