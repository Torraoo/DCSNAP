package dcsnap.model;

import dcsnap.model.Deck;
import dcsnap.ability.Ability;
import dcsnap.ability.ChangeType;
import dcsnap.ability.effect.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DeckFactory {

    private DeckFactory() {}

    public static List<Deck> getPrebuiltDecks() {
        return List.of(createSpeedstersDeck());
    }


    public static Deck createSpeedstersDeck() {
        return new Deck(
                "Speedsters",
                "Movement-heavy deck that wins by repositioning cards and scaling power through moves.",
                List.of(
                        CardFactory.createPlasticMan(),
                        CardFactory.createFlash(),
                        CardFactory.createTheAtom(),
                        CardFactory.createNightcrawler(),
                        CardFactory.createKidFlash(),
                        CardFactory.createCaptainCold(),
                        CardFactory.createDoctorFate(),
                        CardFactory.createWallyWest(),
                        CardFactory.createBlackFlash(),
                        CardFactory.createElongatedMan(),
                        CardFactory.createMirrorMaster(),
                        CardFactory.createTrickster()
                )
        );
    }
}
