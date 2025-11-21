import java.util.ArrayList;
import java.util.List;

public class Player {
    private final String name;
    List<Card> hand;
    List<Card> deck;
    int maxenergy;
    private static final int MAX_HAND = 7;


    public Player(String name) {
        this.name = name;
        this.hand = new ArrayList<>(MAX_HAND);
        this.deck = new ArrayList<>();
        this.maxenergy = 1;
    }

    public List<Card> getDeck() {
        return deck;
    }

    public List<Card> getHand() {
        return hand;
    }

    public int getMaxenergy(){
        return maxenergy;
    }

    public void incrementMaxenergy(){
        maxenergy++;
    }



    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Player)) return false;
        Player p = (Player) o;
        return this.name.equals(p.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
