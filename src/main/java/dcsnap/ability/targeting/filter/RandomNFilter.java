package dcsnap.ability.targeting.filter;

import dcsnap.model.Game;
import dcsnap.model.Target;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class RandomNFilter implements TargetFilter{
    private final int count;
    private final Random random = new Random();

    public RandomNFilter(int count) {
        this.count = count;
    }

    @Override
    public List<Target> filter(Game game, List<Target> targets) {
        if (targets.size() <= count) return targets;

        List<Target> list = new ArrayList<>(targets);
        Collections.shuffle(list);
        return list.subList(0, count);
    }


}
