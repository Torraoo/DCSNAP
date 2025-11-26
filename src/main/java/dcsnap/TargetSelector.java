package dcsnap;

import java.util.List;

public interface TargetSelector {
    public List<Target> selectTargets(Game game, Card source);
}
