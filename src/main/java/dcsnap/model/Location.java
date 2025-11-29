package dcsnap.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;




public class Location implements Target{
    private final String name;
    private final Map<Player,List<Card>> cards = new HashMap<>();
    public static int MAX_CARDS = 4;


    public Location(String name,Player p1,Player p2) {
        this.name = name;
        cards.put(p1, new ArrayList<>(MAX_CARDS));
        cards.put(p2, new ArrayList<>(MAX_CARDS));
    }

    public boolean playCard(Player player,Card card){
        List<Card>  pcards = cards.get(player);
        if (pcards.size() >= MAX_CARDS) return false;
        return pcards.add(card);
    }

    public List<Card> getCards(Player player){
        return cards.get(player);
    }

    public String getName(){
        return name;
    }

    public Map<Player, List<Card>> getCards() {
        return cards;
    }

    public List<Card> getAllCards() {
        List<Card> all = new ArrayList<>();

        for (List<Card> list : cards.values()) {
            all.addAll(list);
        }

        return all;
    }

    public void removeCard(Card card){
        for (List<Card> list : cards.values()) {
            list.remove(card); // remove does nothing if card not present, so it’s safe
        }
    }

    public boolean contains(Card card){
        List<Card> cards = getAllCards();

        for (Card c : cards){
            if (c == card){
                return true;
            }
        }
        return false;
    }

    public int getPower(Player p) {
        int total = 0;

        for (Card c : cards.get(p)) {
            if (c.isRevealed()) {
                total += c.getPower();
            }
        }

        return total;
    }


    public Player getWinner(Player p1,Player p2){
         if (getPower(p1) == getPower(p2)) return null;
         return (getPower(p1)>getPower(p2)) ? p1 : p2;
    }

    public boolean hasSpace(Player p) {
        return cards.get(p).size() < MAX_CARDS;
    }
}
