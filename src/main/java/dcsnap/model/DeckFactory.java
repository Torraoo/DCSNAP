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

        Effect bounce = new BounceEffect();
        Effect doublep = new ChangePowerEffect(ChangeType.MULTIPLY,2);
        TargetSelector eu = new SelectSelf();
        TargetCondition t = new AlwaysTrueTargetCondition();
        Ability bat = new Ability(List.of(doublep,bounce),"ola",eu,t);
        Effect adc = new ChangePowerEffect(ChangeType.ADD,2);
        TargetSelector todos = new AllCardsTargetSelector();
        Ability abc = new Ability(adc,"ola",todos,t);
        deck.add(new Card("Batman",   1, 0, bat));
        deck.add(new Card("Superman",   1, 0, abc));

        deck.add(new Card("Guard 2/3",   2, 3, Ability.NO_ABILITY));
        deck.add(new Card("Guard 2/3",   2, 3, Ability.NO_ABILITY));

        deck.add(new Card("Brute 3/5",   3, 5, Ability.NO_ABILITY));
        deck.add(new Card("Brute 3/5",   3, 5, Ability.NO_ABILITY));

        deck.add(new Card("Runner 1/3",  1, 3, Ability.NO_ABILITY));
        deck.add(new Card("Runner 1/3",  1, 3, Ability.NO_ABILITY));

        deck.add(new Card("Tank 4/7",    4, 7, Ability.NO_ABILITY));
        deck.add(new Card("Tank 4/7",    4, 7, Ability.NO_ABILITY));

        deck.add(new Card("Peasant 0/1", 1, 0, Ability.NO_ABILITY));
        deck.add(new Card("Peasant 0/1", 1, 0, Ability.NO_ABILITY));

        return deck;
    }
}
