package dcsnap.model;

import dcsnap.ability.TriggerType;
import dcsnap.ability.effect.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CardFactoryTest {

    @Test
    void createPlasticMan() {
        Card c = CardFactory.createPlasticMan();
        assertEquals("Plastic Man", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof MoveEffect);
        assertEquals(TriggerType.ON_MOVE, c.getAbilities().get(1).getTriggerType());
    }

    @Test
    void createTheAtom() {
        Card c = CardFactory.createTheAtom();
        assertEquals("The Atom", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof MoveEffect);
    }

    @Test
    void createNightcrawler() {
        Card c = CardFactory.createNightcrawler();
        assertEquals("Nightcrawler", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof MoveHereEffect);
    }

    @Test
    void createDoctorFate() {
        Card c = CardFactory.createDoctorFate();
        assertEquals("Doctor Fate", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof MoveHereEffect);
    }

    @Test
    void createKidFlash() {
        Card c = CardFactory.createKidFlash();
        assertEquals("Kid Flash", c.getName());
        assertEquals(4, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof MoveHereEffect);
    }

    @Test
    void createFlash() {
        Card c = CardFactory.createFlash();
        assertEquals("Flash", c.getName());
        assertEquals(6, c.getBasePower());
        assertEquals(6, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof MoveHereEffect);
    }

    @Test
    void createCaptainCold() {
        Card c = CardFactory.createCaptainCold();
        assertEquals("Captian Cold", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(6, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof PowerFromStatEffect);
    }

    @Test
    void createBlackFlash() {
        Card c = CardFactory.createBlackFlash();
        assertEquals("Black Flash", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(4, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_MOVE, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof DestroyEffect);
    }

    @Test
    void createWallyWest() {
        Card c = CardFactory.createWallyWest();
        assertEquals("Wally West", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_MOVE, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerEffect);
    }

    @Test
    void createTrickster() {
        Card c = CardFactory.createTrickster();
        assertEquals("Trickster", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(0, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof MoveEffect);
        assertEquals(TriggerType.ON_MOVE, c.getAbilities().get(1).getTriggerType());
        assertTrue(c.getAbilities().get(1).getEffect() instanceof DrawCardEffect);
    }

    @Test
    void createMirrorMaster() {
        Card c = CardFactory.createMirrorMaster();
        assertEquals("Mirror Master", c.getName());
        assertEquals(5, c.getBasePower());
        assertEquals(3, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof MoveHereEffect);
    }

    @Test
    void createElongatedMan() {
        Card c = CardFactory.createElongatedMan();
        assertEquals("Elongated Man", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(4, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof PowerFromStatEffect);
    }

    @Test
    void createLobo() {
        Card c = CardFactory.createLobo();
        assertEquals("Lobo", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
        assertEquals(TriggerType.ON_DESTROY, c.getAbilities().get(0).getTriggerType());
        assertEquals(TriggerType.ON_DESTROY, c.getAbilities().get(1).getTriggerType());
    }

    @Test
    void createDestroyDummy() {
        Card c = CardFactory.createDestroyDummy();
        assertEquals("Destroy dummy", c.getName());
        assertEquals(0, c.getBasePower());
        assertEquals(0, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof DestroyEffect);
    }

    @Test
    void createKillerCroc() {
        Card c = CardFactory.createKillerCroc();
        assertEquals("Killer Croc", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof DestroyEffect);
        assertTrue(c.getAbilities().get(1).getEffect() instanceof ChangePowerEffect);
    }

    @Test
    void createMartyr() {
        Card c = CardFactory.createMartyr();
        assertEquals("Martyr", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_DESTROY, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerEffect);
    }

    @Test
    void createExplosiveCorpse() {
        Card c = CardFactory.createExplosiveCorpse();
        assertEquals("Explosive Corpse", c.getName());
        assertEquals(4, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_DESTROY, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof DestroyEffect);
    }

    @Test
    void createLastLaugh() {
        Card c = CardFactory.createLastLaugh();
        assertEquals("Last Laugh", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_DESTROY, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof DrawCardEffect);
    }

    @Test
    void createDoomsday() {
        Card c = CardFactory.createDoomsday();
        assertEquals("Doomsday", c.getName());
        assertEquals(-1, c.getBasePower());
        assertEquals(6, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof PowerFromStatEffect);
    }

    @Test
    void createDeathstroke() {
        Card c = CardFactory.createDeathstroke();
        assertEquals("DeathStroke", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerForEachEffect);
        assertTrue(c.getAbilities().get(1).getEffect() instanceof DestroyEffect);
    }

    @Test
    void createParademonMedic() {
        Card c = CardFactory.createParademonMedic();
        assertEquals("Parademon Medic", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerEffect);
        assertTrue(c.getAbilities().get(1).getEffect() instanceof DestroyEffect);
    }

    @Test
    void createGothamJinx() {
        Card c = CardFactory.createGothamJinx();
        assertEquals("Gotham Jinx", c.getName());
        assertEquals(5, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof DestroyEffect);
    }

    @Test
    void createBane() {
        Card c = CardFactory.createBane();
        assertEquals("Bane", c.getName());
        assertEquals(6, c.getBasePower());
        assertEquals(5, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof DestroyEffect);
        assertTrue(c.getAbilities().get(1).getEffect() instanceof ChangePowerEffect);
    }

    @Test
    void createRasAlGhul() {
        Card c = CardFactory.createRasAlGhul();
        assertEquals("Ra's al Ghul", c.getName());
        assertEquals(5, c.getBasePower());
        assertEquals(3, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_DESTROY, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof SummonCardEffect);
    }

    @Test
    void createRasAlGhulReborn() {
        Card c = CardFactory.createRasAlGhulReborn();
        assertEquals("Ra's al Ghul Reborn", c.getName());
        assertEquals(5, c.getBasePower());
        assertEquals(3, c.getBaseCost());
    }

    @Test
    void createBlackMask() {
        Card c = CardFactory.createBlackMask();
        assertEquals("Black Mask", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof DestroyEffect);
        assertEquals(TriggerType.ON_DESTROY, c.getAbilities().get(1).getTriggerType());
        assertTrue(c.getAbilities().get(1).getEffect() instanceof DrawCardEffect);
    }

    @Test
    void createJunk() {
        Card c = CardFactory.createJunk();
        assertEquals("Junk", c.getName());
        assertEquals(0, c.getBasePower());
        assertEquals(0, c.getBaseCost());
        assertTrue(c.getAbilities().isEmpty());
    }

    @Test
    void createToyman() {
        Card c = CardFactory.createToyman();
        assertEquals("Toyman", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof SummonCardEffect);
    }

    @Test
    void createRiddler() {
        Card c = CardFactory.createRiddler();
        assertEquals("Riddler", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(3, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof SummonCardEffect);
        assertTrue(c.getAbilities().get(1).getEffect() instanceof SummonCardEffect);
    }

    @Test
    void createTwoFace() {
        Card c = CardFactory.createTwoFace();
        assertEquals("Two Face", c.getName());
        assertEquals(-3, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof GoToOtherSideEffect);
    }

    @Test
    void createPenguin() {
        Card c = CardFactory.createPenguin();
        assertEquals("Penguin", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(4, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerEffect);
    }

    @Test
    void createPoisonIvy() {
        Card c = CardFactory.createPoisonivy();
        assertEquals("Poison Ivy", c.getName());
        assertEquals(0, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerEffect);
    }

    @Test
    void createJoker() {
        Card c = CardFactory.createJoker();
        assertEquals("Joker", c.getName());
        assertEquals(-1, c.getBasePower());
        assertEquals(6, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerForEachEffect);
    }

    @Test
    void createHarleyQueen() {
        Card c = CardFactory.createHarleyQueen();
        assertEquals("Harley Queen", c.getName());
        assertEquals(0, c.getBasePower());
        assertEquals(3, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangeCostEffect);
    }

    @Test
    void createCalendarMan() {
        Card c = CardFactory.createCalendarMan();
        assertEquals("Calendar Man", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerEffect);
    }

    @Test
    void createMadHatter() {
        Card c = CardFactory.createMadHatter();
        assertEquals("Mad Hatter", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof SummonCardEffect);
        assertTrue(c.getAbilities().get(1).getEffect() instanceof SummonCardEffect);
    }

    @Test
    void createParademonToken() {
        Card c = CardFactory.createParademonToken();
        assertEquals("Parademon", c.getName());
        assertEquals(6, c.getBasePower());
        assertEquals(0, c.getBaseCost());
    }

    @Test
    void createBoomTube() {
        Card c = CardFactory.createBoomTube();
        assertEquals("Boom Tube", c.getName());
        assertEquals(-3, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof SummonCardEffect);
    }

    @Test
    void createMirrorGate() {
        Card c = CardFactory.createMirrorGate();
        assertEquals("Mirror Gate", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof GoToOtherSideEffect);
    }

    @Test
    void createLexLuthor() {
        Card c = CardFactory.createLexLuthor();
        assertEquals("Lex Luthor", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(5, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerEffect);
    }

    @Test
    void createMaia() {
        Card c = CardFactory.createMaia();
        assertEquals("Maia", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(5, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerEffect);
    }

    @Test
    void createBot() {
        Card c = CardFactory.createBot();
        assertEquals("Bot", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertTrue(c.getAbilities().isEmpty());
    }

    @Test
    void createBraniac() {
        Card c = CardFactory.createBraniac();
        assertEquals("Braniac", c.getName());
        assertEquals(8, c.getBasePower());
        assertEquals(6, c.getBaseCost());
        assertEquals(8, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof SummonCardEffect);
    }

    @Test
    void createBoosterGold() {
        Card c = CardFactory.createBoosterGold();
        assertEquals("Booster Gold", c.getName());
        assertEquals(5, c.getBasePower());
        assertEquals(4, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerEffect);
    }

    @Test
    void createNightwing() {
        Card c = CardFactory.createNightwing();
        assertEquals("NightWing", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(3, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerEffect);
    }

    @Test
    void createRobin() {
        Card c = CardFactory.createRobin();
        assertEquals("Robin", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof DrawCardEffect);
    }

    @Test
    void createWonderWoman() {
        Card c = CardFactory.createWonderWoman();
        assertEquals("Wonder Woman", c.getName());
        assertEquals(4, c.getBasePower());
        assertEquals(5, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerForEachEffect);
    }

    @Test
    void createSupergirl() {
        Card c = CardFactory.createSupergirl();
        assertEquals("Supergirl", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(3, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerForEachEffect);
    }

    @Test
    void createBatgirl() {
        Card c = CardFactory.createBatgirl();
        assertEquals("Batgirl", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof AddToHandEffect);
    }

    @Test
    void createBlueBeetle() {
        Card c = CardFactory.createBlueBeetle();
        assertEquals("Blue Beetle", c.getName());
        assertEquals(4, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof AddToHandEffect);
    }

    @Test
    void createSwampThing() {
        Card c = CardFactory.createSwampThing();
        assertEquals("Swamp Thing", c.getName());
        assertEquals(4, c.getBasePower());
        assertEquals(4, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerForEachEffect);
    }

    @Test
    void createAmbushBug() {
        Card c = CardFactory.createAmbushBug();
        assertEquals("Ambush Bug", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof SummonCardEffect);
    }

    @Test
    void createBatman() {
        Card c = CardFactory.createBatman();
        assertEquals("Batman", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(4, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof PowerFromStatEffect);
    }

    @Test
    void createAlfred() {
        Card c = CardFactory.createAlfred();
        assertEquals("Alfred Pennyworth", c.getName());
        assertEquals(0, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof PowerFromStatEffect);
    }

    @Test
    void createAquaman() {
        Card c = CardFactory.createAquaman();
        assertEquals("Aquaman", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePlayerMaxEnergyEffect);
        assertTrue(c.getAbilities().get(1).getEffect() instanceof ChangePlayerMaxEnergyEffect);
    }

    @Test
    void createSuperman() {
        Card c = CardFactory.createSuperman();
        assertEquals("Superman", c.getName());
        assertEquals(5, c.getBasePower());
        assertEquals(3, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangeCostEffect);
        assertTrue(c.getAbilities().get(1).getEffect() instanceof BounceEffect);
    }

    @Test
    void createCyborg() {
        Card c = CardFactory.createCyborg();
        assertEquals("Cyborg", c.getName());
        assertEquals(0, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerForEachEffect);
        assertTrue(c.getAbilities().get(1).getEffect() instanceof BounceEffect);
    }

    @Test
    void createJasonTodd() {
        Card c = CardFactory.createJasonTodd();
        assertEquals("Jason Todd", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(5, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof ChangePowerForEachEffect);
    }

    @Test
    void createBatarang() {
        Card c = CardFactory.createBatarang();
        assertEquals("Batarang", c.getName());
        assertEquals(-2, c.getBasePower());
        assertEquals(0, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof BounceEffect);
    }

    @Test
    void createCommissionerGordon() {
        Card c = CardFactory.createCommissionerGordon();
        assertEquals("Commissioner Gordon", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof AddToHandEffect);
    }

    @Test
    void createCatwoman() {
        Card c = CardFactory.createCatwoman();
        assertEquals("Catwoman", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof PowerFromStatEffect);
    }
}
