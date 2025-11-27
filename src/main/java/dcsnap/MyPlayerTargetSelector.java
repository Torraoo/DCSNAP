package dcsnap;

import java.util.List;

public class MyPlayerTargetSelector implements TargetSelector{


    @Override
    public List<Target> selectTargets(Game game, Card source) {
        return List.of();
    }
}
