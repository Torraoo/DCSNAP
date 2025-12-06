package dcsnap.model;

import dcsnap.ability.Ability;
import dcsnap.ability.ChangeType;
import dcsnap.ability.effect.*;
import dcsnap.ability.targeting.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DeckFactory {

    private DeckFactory() {}

    public static List<Card> createTestDeck() {
        List<Card> deck = new ArrayList<>();
        deck.add(CardFactory.createWonderGirl());
        deck.add(CardFactory.createTheAtom());
        deck.add(CardFactory.createJoker());
        deck.add(CardFactory.createSuperman());
        deck.add(CardFactory.createWonderWoman());
        deck.add(CardFactory.createBatman());
        deck.add(CardFactory.createFlash());
        deck.add(CardFactory.createGreenArrow());
        deck.add(CardFactory.createStarfire());
        deck.add(CardFactory.createBeastBoy());
        deck.add(CardFactory.createCyborg());
        deck.add(CardFactory.createRaven());
        deck.add(CardFactory.createAquaman());
        deck.add(CardFactory.createPoisonIvy());
        deck.add(CardFactory.createDeathstroke());
        deck.add(CardFactory.createTwoFace());
        deck.add(CardFactory.createDarkseid());
        deck.add(CardFactory.createReverseFlash());
        deck.add(CardFactory.createBlackAdam());
        deck.add(CardFactory.createLexLuthor());
        deck.add(CardFactory.createHarleyQuinn());
        deck.add(CardFactory.createMadHatter());
        deck.add(CardFactory.createGreenLantern());
        deck.add(CardFactory.createCatwoman());
        deck.add(CardFactory.createPenguin());
        deck.add(CardFactory.createNightwing());
        deck.add(CardFactory.createBatgirl());
        deck.add(CardFactory.createSupergirl());

        Collections.shuffle(deck);
        return deck.subList(0,12);
    }
}
