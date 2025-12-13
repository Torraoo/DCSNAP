package dcsnap.model;

import dcsnap.ability.Ability;
import dcsnap.ability.TriggerType;
import dcsnap.model.Game;
import dcsnap.model.Card;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class CardTest {

    @Test
    void cardStoresConstructorValues() {
        Ability ability = Mockito.mock(Ability.class);
        Card card = new Card("Batman", "Desc", 5, 3, ability);

        assertEquals("Batman", card.getName());
        assertEquals(5, card.getBasePower());
        assertEquals(3, card.getBaseCost());

        // Verifica se os valores passados no construtor são armazenados corretamente.
    }

    @Test
    void cardInitialPowerAndCostMatchBaseValues() {
        Ability ability = Mockito.mock(Ability.class);
        Card card = new Card("Batman", "Desc", 5, 3, ability);

        assertEquals(5, card.getPower());
        assertEquals(3, card.getCost());

        // Verifica se o poder e custo iniciais correspondem aos valores base.
    }

    @Test
    void cardCostCanBeUpdatedIndependentlyFromBaseCost() {
        Ability ability = Mockito.mock(Ability.class);
        Card card = new Card("Batman", "Desc", 5, 3, ability);

        card.setCost(2);

        assertEquals(2, card.getCost());        // updated value
        assertEquals(3, card.getBaseCost());    // base value unchanged

        // Verifica se alterar o custo atual não afeta o custo base.
    }

    @Test
    void cardPowerCanBeUpdatedIndependentlyFromBasePower() {
        Ability ability = Mockito.mock(Ability.class);
        Card card = new Card("Batman", "Desc", 5, 3, ability);

        card.setPower(2);

        assertEquals(2, card.getPower());        // updated value
        assertEquals(5, card.getBasePower());    // base value unchanged

        // Verifica se alterar o poder atual não afeta o poder base.
    }

    @Test
    void CardActivateTest(){
        Ability ability = Mockito.mock(Ability.class);
        Game game = Mockito.mock(Game.class);

        Card card = new Card("Batman", "Desc", 5, 3, ability);
        card.activate(game);

        verify(ability).activate(game, card, TriggerType.ON_REVEAL);

        // Verifica se chamar activate(game) delega para a habilidade com o tipo ON_REVEAL.
    }
}