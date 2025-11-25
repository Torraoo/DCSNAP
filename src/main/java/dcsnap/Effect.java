package dcsnap;

public interface Effect {
    public abstract void activate(Game game, Card card, Target target);
}
