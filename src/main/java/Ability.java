import java.util.List;

public abstract class Ability {
    private List<Effect> effects;
    String description;

    public abstract void activate(Game game,Card card);

}
