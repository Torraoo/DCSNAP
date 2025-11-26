package dcsnap;

import java.util.Collections;
import java.util.List;

public class SelectSelf implements TargetSelector {

    @Override
    public List<Target> selectTargets(Game game, Card source) {
        return Collections.singletonList(source); // source is a Target (Card implements Target)
    }
}
