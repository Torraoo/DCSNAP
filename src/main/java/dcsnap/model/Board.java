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

    public Player getWinner(Player pl1, Player pl2) {
        int p1Wins = 0;
        int p2Wins = 0;
        int p1PowerTotal = 0;
        int p2PowerTotal = 0;

        for (Location l : getLocations()) {
            Player lw = l.getWinner(pl1, pl2);

            int p1Power = l.getPower(pl1);
            int p2Power = l.getPower(pl2);

            p1PowerTotal += p1Power;
            p2PowerTotal += p2Power;

            if (lw == pl1) p1Wins++;
            else if (lw == pl2) p2Wins++;
        }

        if (p1Wins > p2Wins) return pl1;
        if (p2Wins > p1Wins) return pl2;

        if (p1PowerTotal > p2PowerTotal) return pl1;
        if (p2PowerTotal > p1PowerTotal) return pl2;

        return null;
    }

    public Location getLocationOf(Card card) {
        for (Location loc : getLocations()) {
            if (loc.contains(card)) {
                return loc;
            }
        }
        return null;
    }


}
