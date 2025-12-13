package dcsnap.model;

import dcsnap.ability.effect.DestroyEffect;
import dcsnap.ability.effect.SummonCardEffect;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CardFactoryTest {

   /* @Test
    void createJoker_CheckStatsAndAbilities() {
        Card card = CardFactory.createJoker();
        assertEquals("Joker", card.getName());
        assertEquals(5, card.getBasePower());
        assertEquals(3, card.getBaseCost());
        assertEquals(2, card.getAbilities().size());

        // Verifica se a carta Joker é criada com as propriedades corretas e 2 habilidades.
    }

    @Test
    void createBatman_CheckStatsAndAbilities() {
        Card card = CardFactory.createBatman();
        assertEquals("Batman", card.getName());
        assertEquals(4, card.getBasePower());
        assertEquals(3, card.getBaseCost());
        assertEquals(1, card.getAbilities().size());

        // Verifica se a carta Batman é criada com as propriedades corretas e 1 habilidade.
    }

    @Test
    void createSuperman_CheckStatsAndAbilities() {
        Card card = CardFactory.createSuperman();
        assertEquals("Superman", card.getName());
        assertEquals(5, card.getBasePower());
        assertEquals(3, card.getBaseCost());
        assertEquals(2, card.getAbilities().size());

        // Verifica se a carta Superman é criada com as propriedades corretas e 2 habilidades.
    }

    @Test
    void createDarkseid_CheckStatsAndAbilities() {
        Card card = CardFactory.createDarkseid();
        assertEquals("Darkseid", card.getName());
        assertEquals(6, card.getBasePower());
        assertEquals(5, card.getBaseCost());
        assertEquals(2, card.getAbilities().size());

        // Verifica se a carta Darkseid é criada com as propriedades corretas e 2 habilidades.
    }

    @Test
    void createGreenLantern_CheckStatsAndAbilities() {
        Card card = CardFactory.createGreenLantern();
        assertEquals("Green Lantern", card.getName());
        assertEquals(3, card.getBasePower());
        assertEquals(3, card.getBaseCost());
        assertEquals(1, card.getAbilities().size());

        // Verifica se a carta Green Lantern é criada com as propriedades corretas e 1 habilidade.
    }

    @Test
    void createCatwoman_CheckStatsAndAbilities() {
        Card card = CardFactory.createCatwoman();
        assertEquals("Catwoman", card.getName());
        assertEquals(1, card.getBasePower());
        assertEquals(2, card.getBaseCost());
        assertEquals(1, card.getAbilities().size());

        // Verifica se a carta Catwoman é criada com as propriedades corretas e 1 habilidade.
    }

    @Test
    void createWonderWoman() {
        Card c = CardFactory.createWonderWoman();
        assertEquals("Wonder Woman", c.getName());
        assertEquals(5, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
    }

    @Test
    void createFlash() {
        Card c = CardFactory.createFlash();
        assertEquals("The Flash", c.getName());
        assertEquals(4, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertFalse(c.getAbilities().isEmpty());
    }

    @Test
    void createGreenArrow() {
        Card c = CardFactory.createGreenArrow();
        assertEquals("Green Arrow", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(4, c.getBaseCost());
    }

    @Test
    void createStarfire() {
        Card c = CardFactory.createStarfire();
        assertEquals("StarFire", c.getName());
        assertEquals(6, c.getBasePower());
        assertEquals(1, c.getBaseCost());
    }

    @Test
    void createBeastBoy() {
        Card c = CardFactory.createBeastBoy();
        assertEquals("Beast Boy", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(5, c.getBaseCost());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof SummonCardEffect);
    }

    @Test
    void createCyborg() {
        Card c = CardFactory.createCyborg();
        assertEquals("Cyborg", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
    }

    @Test
    void createRaven() {
        Card c = CardFactory.createRaven();
        assertEquals("Raven", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(1, c.getBaseCost());
    }

    @Test
    void createAquaman() {
        Card c = CardFactory.createAquaman();
        assertEquals("Aquaman", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(3, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
    }

    @Test
    void createDeathstroke() {
        Card c = CardFactory.createDeathstroke();
        assertEquals("Deathstroke", c.getName());
        assertEquals(4, c.getBasePower());
        assertEquals(3, c.getBaseCost());
    }

    @Test
    void createPoisonIvy() {
        Card c = CardFactory.createPoisonIvy();
        assertEquals("Poison Ivy", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(2, c.getBaseCost());
    }

    @Test
    void createTwoFace() {
        Card c = CardFactory.createTwoFace();
        assertEquals("TwoFace", c.getName());
        assertEquals(-3, c.getBasePower());
        assertEquals(2, c.getBaseCost());
    }

    @Test
    void createBlackAdam() {
        Card c = CardFactory.createBlackAdam();
        assertEquals("BlackAdam", c.getName());
        assertEquals(-8, c.getBasePower());
        assertEquals(4, c.getBaseCost());
    }

    @Test
    void createScarecrow() {
        Card c = CardFactory.createScarecrow();
        assertEquals("Scarecrow", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(2, c.getBaseCost());
    }

    @Test
    void createReverseFlash() {
        Card c = CardFactory.createReverseFlash();
        assertEquals("ReverseFlash", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
    }

    @Test
    void createLexLuthor() {
        Card c = CardFactory.createLexLuthor();
        assertEquals("Lex Luthor", c.getName());
        assertEquals(0, c.getBasePower());
        assertEquals(6, c.getBaseCost());
    }

    @Test
    void createHarleyQuinn() {
        Card c = CardFactory.createHarleyQuinn();
        assertEquals("Harley Quinn", c.getName());
        assertEquals(1, c.getBasePower());
        assertEquals(3, c.getBaseCost());
        assertTrue(c.getAbilities().get(0).getEffect() instanceof DestroyEffect);
    }

    @Test
    void createMadHatter() {
        Card c = CardFactory.createMadHatter();
        assertEquals("Mad Hatter", c.getName());
        assertEquals(5, c.getBasePower());
        assertEquals(1, c.getBaseCost());
    }

    @Test
    void createPenguin() {
        Card c = CardFactory.createPenguin();
        assertEquals("Penguin", c.getName());
        assertEquals(6, c.getBasePower());
        assertEquals(3, c.getBaseCost());
    }

    @Test
    void createNightwing() {
        Card c = CardFactory.createNightwing();
        assertEquals("Nightwing", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(3, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
    }

    @Test
    void createBatgirl() {
        Card c = CardFactory.createBatgirl();
        assertEquals("Batgirl", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(2, c.getBaseCost());
        assertEquals(2, c.getAbilities().size());
    }

    @Test
    void createSupergirl() {
        Card c = CardFactory.createSupergirl();
        assertEquals("Supergirl", c.getName());
        assertEquals(2, c.getBasePower());
        assertEquals(3, c.getBaseCost());
    }

    @Test
    void createTheAtom() {
        Card c = CardFactory.createTheAtom();
        assertEquals("The Atom", c.getName());
        assertEquals(3, c.getBasePower());
        assertEquals(1, c.getBaseCost());
    }
*/
}