package dcsnap.model;

import dcsnap.ability.effect.DestroyEffect;
import dcsnap.ability.effect.MoveEffect;
import dcsnap.ability.effect.SummonCardEffect;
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
        // Verifica se Plastic Man é criado com as estatísticas corretas e 2 habilidades (Move + Buff).
    }

    @Test
    void createTheAtom() {
        Card c = CardFactory.createTheAtom();
        assertEquals("The Atom", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertEquals(1, c.getAbilities().size());
        // Verifica se The Atom é criado com as estatísticas corretas e habilidade de movimento.
    }

    @Test
    void createFlash() {
        Card c = CardFactory.createFlash();
        assertEquals("Flash", c.getName());
        assertEquals(6, c.getBasePower());
        assertEquals(6, c.getBaseCost());
        assertFalse(c.getAbilities().isEmpty());
    }

    @Test
    void createCaptainCold() {
        Card c = CardFactory.createCaptainCold();
        assertEquals("Captian Cold", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(6, c.getBaseCost());
    }

    @Test
    void createKidFlash() {
        Card c = CardFactory.createKidFlash();
        assertEquals("Kid Flash", c.getName());
        assertEquals(4, c.getBasePower());
        assertEquals(2, c.getBaseCost());
    }

    @Test
    void createDoctorFate() {
        Card c = CardFactory.createDoctorFate();
        assertEquals("Doctor Fate", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(2, c.getBaseCost());
    }

    @Test
    void createLobo() {
        Card c = CardFactory.createLobo();
        assertEquals("Lobo", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(1, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
    }

    @Test
    void createKillerCroc() {
        Card c = CardFactory.createKillerCroc();
        assertEquals("Killer Croc", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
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
        // Verifica se Deathstroke é criado com as estatísticas corretas e 2 habilidades.
    }

    @Test
    void createBane() {
        Card c = CardFactory.createBane();
        assertEquals("Bane", c.getName());
        assertEquals(6, c.getBasePower());
        assertEquals(5, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
    }

    @Test
    void createRasAlGhul() {
        Card c = CardFactory.createRasAlGhul();
        assertEquals("Ra's al Ghul", c.getName());
        assertEquals(5, c.getBasePower());
        assertEquals(3, c.getBaseCost());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof SummonCardEffect);
    }
}