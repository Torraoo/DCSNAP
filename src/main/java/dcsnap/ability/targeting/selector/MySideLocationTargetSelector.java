package dcsnap.ability.targeting.selector;

import dcsnap.model.Card;
import dcsnap.model.Target;
import dcsnap.model.Board;
import dcsnap.model.Game;
import dcsnap.model.Location;
import dcsnap.model.Player;

import java.util.ArrayList;
import java.util.List;

public class MySideLocationTargetSelector implements TargetSelector{

    @Override
    public List<Target> selectTargets(Game game, Card source) {
        Board b = game.getBoard();
        List<Location> locations = b.getLocations();
        Player owner = game.getOwnerof(source);

        for (Location l : locations) {
            if (l.contains(source)) {
                List<Target> targets = new ArrayList<>();

                // Add only the cards owned by the same player
                for (Card c : l.getAllCards()) {
                    if (game.getOwnerof(c) == owner) {
                        targets.add(c);  // Card implements Target
                    }
                }

                return targets;
            }
            }
        return List.of();
    }
}
