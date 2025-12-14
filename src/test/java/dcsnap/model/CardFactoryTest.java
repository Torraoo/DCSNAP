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
        // Verifica stats e número de habilidades.
    }

    @Test
    void createTheAtom() {
        Card c = CardFactory.createTheAtom();
        assertEquals("The Atom", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        // Verifica The Atom.
    }

    @Test
    void createNightcrawler() {
        Card c = CardFactory.createNightcrawler();
        assertEquals("Nightcrawler", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof MoveHereEffect);
        // Verifica Nightcrawler e o seu efeito de puxar (MoveHere).
    }

    @Test
    void createDoctorFate() {
        Card c = CardFactory.createDoctorFate();
        assertEquals("Doctor Fate", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        // Verifica Doctor Fate.
    }

    @Test
    void createKidFlash() {
        Card c = CardFactory.createKidFlash();
        assertEquals("Kid Flash", c.getName());
        assertEquals(4, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        // Verifica Kid Flash.
    }

    @Test
    void createFlash() {
        Card c = CardFactory.createFlash();
        assertEquals("Flash", c.getName());
        assertEquals(6, c.getBasePower());
        assertEquals(6, c.getBaseCost());
        // Verifica Flash.
    }

    @Test
    void createCaptainCold() {
        Card c = CardFactory.createCaptainCold();
        assertEquals("Captian Cold", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(6, c.getBaseCost());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
        // Verifica Captain Cold e se a habilidade é On Going.
    }

    @Test
    void createBlackFlash() {
        Card c = CardFactory.createBlackFlash();
        assertEquals("Black Flash", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(4, c.getBaseCost());
        assertEquals(TriggerType.ON_MOVE, c.getAbilities().get(0).getTriggerType());
        // Verifica Black Flash e trigger On Move.
    }

    @Test
    void createWallyWest() {
        Card c = CardFactory.createWallyWest();
        assertEquals("Wally West", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        // Verifica Wally West.
    }

    @Test
    void createTrickster() {
        Card c = CardFactory.createTrickster();
        assertEquals("Trickster", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(0, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
        // Verifica Trickster e as suas 2 habilidades.
    }

    @Test
    void createMirrorMaster() {
        Card c = CardFactory.createMirrorMaster();
        assertEquals("Mirror Master", c.getName());
        assertEquals(5, c.getBasePower());
        assertEquals(3, c.getBaseCost());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof MoveHereEffect);
    }

    @Test
    void createElongatedMan() {
        Card c = CardFactory.createElongatedMan();
        assertEquals("Elongated Man", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(4, c.getBaseCost());
        assertEquals(TriggerType.ON_GOING, c.getAbilities().get(0).getTriggerType());
    }

    @Test
    void createLobo() {
        Card c = CardFactory.createLobo();
        assertEquals("Lobo", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(1, c.getBaseCost());
    }

    @Test
    void createDestroyDummy() {
        Card c = CardFactory.createDestroyDummy();
        assertEquals("Destroy dummy", c.getName());
        assertEquals(0, c.getBasePower());
        assertEquals(0, c.getBaseCost());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof DestroyEffect);
    }

    @Test
    void createKillerCroc() {
        Card c = CardFactory.createKillerCroc();
        assertEquals("Killer Croc", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(2, c.getBaseCost());
    }

    @Test
    void createMartyr() {
        Card c = CardFactory.createMartyr();
        assertEquals("Martyr", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertEquals(TriggerType.ON_DESTROY, c.getAbilities().get(0).getTriggerType());
    }

    @Test
    void createExplosiveCorpse() {
        Card c = CardFactory.createExplosiveCorpse();
        assertEquals("Explosive Corpse", c.getName());
        assertEquals(4, c.getBasePower());
        assertEquals(2, c.getBaseCost());
    }

    @Test
    void createLastLaugh() {
        Card c = CardFactory.createLastLaugh();
        assertEquals("Last Laugh", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof DrawCardEffect);
    }

    @Test
    void createDoomsday() {
        Card c = CardFactory.createDoomsday();
        assertEquals("Doomsday", c.getName());
        assertEquals(-1, c.getBasePower());
        assertEquals(6, c.getBaseCost());
    }

    @Test
    void createDeathstroke() {
        Card c = CardFactory.createDeathstroke();
        assertEquals("DeathStroke", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
    }

    @Test
    void createParademonMedic() {
        Card c = CardFactory.createParademonMedic();
        assertEquals("Parademon Medic", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(2, c.getBaseCost());
    }

    @Test
    void createGothamJinx() {
        Card c = CardFactory.createGothamJinx();
        assertEquals("Gotham Jinx", c.getName());
        assertEquals(5, c.getBasePower());
        assertEquals(1, c.getBaseCost());
    }

    @Test
    void createBane() {
        Card c = CardFactory.createBane();
        assertEquals("Bane", c.getName());
        assertEquals(6, c.getBasePower());
        assertEquals(5, c.getBaseCost());
    }

    @Test
    void createRasAlGhul() {
        Card c = CardFactory.createRasAlGhul();
        assertEquals("Ra's al Ghul", c.getName());
        assertEquals(5, c.getBasePower());
        assertEquals(3, c.getBaseCost());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof SummonCardEffect);
    }

    @Test
    void createRasAlGhulReborn() {
        Card c = CardFactory.createRasAlGhulReborn();
        assertEquals("Ra's al Ghul Reborn", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(5, c.getBaseCost());
    }

    @Test
    void createBlackMask() {
        Card c = CardFactory.createBlackMask();
        assertEquals("Black Mask", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(2, c.getBaseCost());
    }

}
