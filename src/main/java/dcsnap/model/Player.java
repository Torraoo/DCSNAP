package dcsnap.model;

import dcsnap.model.Deck;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Player implements Target {
    private final String name;
    List<Card> hand;
    List<Card> deck;
    int currentenergy;
    int maxenergy;
    private static final int MAX_HAND = 7;


    public Player(String name) {
        this.name = name;
        this.hand = new ArrayList<>(MAX_HAND);
        this.deck = new ArrayList<>();
        this.maxenergy = 1;
        this.currentenergy = 1;
    }

    public String getName(){
        return name;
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

    public void setMaxenergy(int amount) { maxenergy = amount;}

    public void incrementMaxenergy(){
        maxenergy++;
    }

    public boolean addToHand(Card c){
        if (hand.size()<MAX_HAND){
            hand.add(c);
            return true;
        }
        return false;
    }

    public void refillEnergy(){
        this.currentenergy = maxenergy;
    }

    public boolean drawCard() {
        if (deck.isEmpty()) return false;

        Card top = deck.get(0);

        if (addToHand(top)) {
            deck.remove(0);
            return true;
        }
        return false;
    }

    public void setDeck(Deck deck) {
        this.deck.clear();
        this.deck.addAll(deck.getCards());
    }

    public void shuffleDeck(){
        Collections.shuffle(deck);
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

    public int getCurrentenergy() {
        return currentenergy;
    }
}
