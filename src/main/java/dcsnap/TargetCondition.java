package dcsnap;

public interface TargetCondition {
    boolean matches(Game game,Target source,Target target);
}
