package dcsnap.model;

import dcsnap.ability.Ability;
import dcsnap.ability.ChangeType;
import dcsnap.ability.effect.*;
import dcsnap.ability.targeting.*;

import java.util.ArrayList;
import java.util.List;

public final class DeckFactory {

    private DeckFactory() {}

    public static List<Card> createTestDeck() {
        List<Card> deck = new ArrayList<>();

        deck.add(CardFactory.createJoker());

        deck.add(CardFactory.createSuperman());
        deck.add(CardFactory.createWonderWoman());

        deck.add(new Card("Brute 3/5","No ability",   3, 1, Ability.NO_ABILITY));
        deck.add(new Card("Brute 3/5", "No ability",  3, 1, Ability.NO_ABILITY));

        deck.add(new Card("Runner 1/3","No ability",  1, 2, Ability.NO_ABILITY));
        deck.add(new Card("Runner 1/3","No ability",  1, 2, Ability.NO_ABILITY));

        deck.add(new Card("Tank 4/7","No ability",    4, 3, Ability.NO_ABILITY));
        deck.add(new Card("Tank 4/7",    "No ability",4, 3, Ability.NO_ABILITY));

        deck.add(new Card("Peasant 0/1", "No ability",1, 0, Ability.NO_ABILITY));
        deck.add(new Card("Peasant 0/1","No ability", 1, 0, Ability.NO_ABILITY));

        return deck;
    }
}
