package dcsnap.model;

import dcsnap.ability.Ability;
import dcsnap.ability.ChangeType;
import dcsnap.ability.effect.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DeckFactory {

    private DeckFactory() {}

    public static List<Card> createSpeedsterDeck() {
        List<Card> deck = new ArrayList<>();
        deck.add(CardFactory.createPlasticMan());
        deck.add(CardFactory.createFlash());
        deck.add(CardFactory.createTheAtom());
        deck.add(CardFactory.createNightcrawler());
        deck.add(CardFactory.createKidFlash());
        deck.add(CardFactory.createCaptainCold());
        deck.add(CardFactory.createDoctorFate());
        deck.add(CardFactory.createWallyWest());
        deck.add(CardFactory.createBlackFlash());
        deck.add(CardFactory.createElongatedMan());
        deck.add(CardFactory.createMirrorMaster());
        deck.add(CardFactory.createTrickster());

        return deck;
    }
}
