package dcsnap.model;


import java.util.ArrayList;
import java.util.List;

public class Board {
    private final Location left;
    private final Location middle;
    private final Location right;

    public Board(Location left,Location middle,Location right){
        this.left = left;
        this.middle = middle;
        this.right = right;
    }

    public Location getLeft(){
        return left;
    }

    public Location getMiddle(){
        return middle;
    }

    public Location getRight(){
        return right;
    }

    public List<Location> getLocations() {
        return List.of(left, middle, right);
    }


    public List<Card> getCards(Player p1){
        List<Card> cards = new ArrayList<>();
        cards.addAll(left.getCards(p1));
        cards.addAll(middle.getCards(p1));
        cards.addAll(right.getCards(p1));
        return cards;
    }

    public List<Card> getAllCards(){
        List<Card> all = new ArrayList<>();

        all.addAll(left.getAllCards());
        all.addAll(middle.getAllCards());
        all.addAll(right.getAllCards());
        return all;
    }

    public void removeCard(Card card){
        left.removeCard(card);
        middle.removeCard(card);
        right.removeCard(card);
    }

    public Location getLocation(int index) {
        return switch (index) {
            case 0 -> left;
            case 1 -> middle;
            case 2 -> right;
            default -> throw new IllegalArgumentException("Invalid lane index: " + index);
        };
    }

    public Player getWinner(){


    }
}
