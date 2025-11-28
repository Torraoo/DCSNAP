package dcsnap.model;

import dcsnap.ability.Ability;

import java.util.ArrayList;
import java.util.List;

public final class CardPool {

    private CardPool() {}

    public static List<Card> getBasicCards() {
        List<Card> cards = new ArrayList<>();

        cards.add(new Card("Grunt 1/2", 1, 2, Ability.NO_ABILITY));


        return cards;
    }
}
