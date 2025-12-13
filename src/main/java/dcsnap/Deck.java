package dcsnap;

import dcsnap.model.Card;

import java.util.List;

public final class Deck {
    private final String name;
    private final String description;
    private final List<Card> cards;

    public Deck(String name, String description, List<Card> cards) {
        this.name = name;
        this.description = description;
        this.cards = List.copyOf(cards);
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public List<Card> getCards() {
        return cards;
    }
}
