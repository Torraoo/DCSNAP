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
        return List.of(createSpeedstersDeck(),createDestroyDeck(),createClogDeck(),createZooDeck(),createBounceDeck());
    }

    public static Deck createBounceDeck(){
        return new Deck(
                "Bounce Deck",
                "Reuse your own cards by returning them to hand for value scaling power from bounces, drawing extra cards, reducing costs, and replaying strong on-reveal effects to snowball tempo and finish big.",
                List.of(
                        CardFactory.createBatman(),
                        CardFactory.createAlfred(),
                        CardFactory.createAquaman(),
                        CardFactory.createSuperman(),
                        CardFactory.createCyborg(),
                        CardFactory.createJasonTodd(),
                        CardFactory.createCommissionerGordon(),
                        CardFactory.createCatwoman(),
                        CardFactory.createBoomTube(),
                        CardFactory.createAmbushBug(),
                        CardFactory.createBlueBeetle(),
                        CardFactory.createRobin()
                )
        );
    }

    public static Deck createZooDeck(){
        return new Deck(
                "Zoo Deck",
                "Floods locations with many cards and stacks ongoing buffs that scale with board presence.",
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
                "Clogs enemy locations with Junk, swaps card sides, and applies ongoing debuffs to restrict space and power.",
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
                "Destroys allied cards to trigger power boosts, revives, summons, and card draw for explosive turns.",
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
