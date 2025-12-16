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
        return List.of(createSpeedstersDeck(),createDestroyDeck(),createClogDeck(),createZooDeck());
    }

    public static Deck createZooDeck(){
        return new Deck(
                "Zoo Deck",
                "Zoo deck",
                List.of(
                        CardFactory.createMaia(),
                        CardFactory.createBraniac(),
                        CardFactory.createBatgirl(),
                        CardFactory.createNightwing(),
                        CardFactory.createPoisonivy(),
                        CardFactory.createSupergirl(),
                        CardFactory.createBoosterGold(),
                        CardFactory.createRobin(),
                        CardFactory.createWonderWoman(),
                        CardFactory.createBlueBeetle(),
                        CardFactory.createSwampThing(),
                        CardFactory.createAmbushBug()
                )
        );
    }

    public static Deck createClogDeck(){
        return new Deck(
                "Clog deck",
                "Clog deck",
                List.of(
                        CardFactory.createToyman(),
                        CardFactory.createRiddler(),
                        CardFactory.createTwoFace(),
                        CardFactory.createPenguin(),
                        CardFactory.createPoisonivy(),
                        CardFactory.createHarleyQueen(),
                        CardFactory.createJoker(),
                        CardFactory.createBoomTube(),
                        CardFactory.createMirrorGate(),
                        CardFactory.createMadHatter(),
                        CardFactory.createCalendarMan(),
                        CardFactory.createLexLuthor()
                )
        );
    }

    public static Deck createDestroyDeck(){
        return new Deck(
                "Destroy Deck",
                "Destroy deck",
                List.of(
                        CardFactory.createLobo(),
                        CardFactory.createKillerCroc(),
                        CardFactory.createMartyr(),
                        CardFactory.createExplosiveCorpse(),
                        CardFactory.createLastLaugh(),
                        CardFactory.createDoomsday(),
                        CardFactory.createDeathstroke(),
                        CardFactory.createParademonMedic(),
                        CardFactory.createGothamJinx(),
                        CardFactory.createBane(),
                        CardFactory.createRasAlGhul(),
                        CardFactory.createBlackMask()
                )
        );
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
