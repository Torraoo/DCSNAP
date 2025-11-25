package dcsnap;

public class AlwaysTrueTargetCondition implements TargetCondition{

    @Override
        public boolean matches(Game game, Target source,Target target) {
            return true;
        }


}
