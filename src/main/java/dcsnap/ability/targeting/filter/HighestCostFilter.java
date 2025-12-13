package dcsnap.ability.targeting.filter;

import dcsnap.model.Card;
import dcsnap.model.Game;
import dcsnap.model.Target;

import java.util.ArrayList;
import java.util.List;

public class HighestCostFilter implements TargetFilter{
    private final int count;

    public HighestCostFilter(int count){
        this.count = count;
    }

    @Override
    public List<Target> filter(Game game, List<Target> targets) {
        List<Card> cards = new ArrayList<>();

        for (Target t : targets) {
            if (t instanceof Card c) {
                cards.add(c);
            }
        }
        if (cards.isEmpty()) return List.of();

        int highest = cards.get(0).getCost();
        for (Card c : cards) {
            if (c.getCost() > highest) {
                highest = c.getCost();
            }
        }
        List<Target> result = new ArrayList<>();
        for (Card c : cards) {
            if (c.getCost() == highest) {
                result.add(c);
            }
        }

        return result.subList(0, count);
    }
}
