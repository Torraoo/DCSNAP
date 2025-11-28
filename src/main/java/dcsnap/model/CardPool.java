package dcsnap.model;

import dcsnap.ability.Ability;

import java.util.ArrayList;
import java.util.List;

public final class CardPool {

    private CardPool() {}

    public static List<Card> getBasicCards() {
        List<Card> cards = new ArrayList<>();

        cards.add(new Card("Grunt 1/2", 1, 2, Ability.NO_ABILITY));
        cards.add(new Card("Guard 2/3", 2, 3, Ability.NO_ABILITY));
        cards.add(new Card("Brute 3/5", 3, 5, Ability.NO_ABILITY));
        cards.add(new Card("Runner 1/3", 1, 3, Ability.NO_ABILITY));
        cards.add(new Card("Tank 4/7", 4, 7, Ability.NO_ABILITY));
        cards.add(new Card("Peasant 0/1", 1, 0, Ability.NO_ABILITY)); // power 1, cost 0

        return cards;
    }
}
